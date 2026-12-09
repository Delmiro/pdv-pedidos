package com.pdv.pedidos.desktop.ui;

import com.pdv.pedidos.desktop.client.ClientePedidos;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

final class MonitorStatus {

    static final int INTERVALO_MS = 4000;

    private final ClientePedidos cliente;
    private final JanelaPedidos janela;
    private final Set<UUID> aguardando;
    private final Timer timer;
    private boolean consultando;

    MonitorStatus(ClientePedidos cliente, JanelaPedidos janela) {
        this.cliente = cliente;
        this.janela = janela;
        this.aguardando = new LinkedHashSet<UUID>();
        this.timer = criarTimer();
        this.timer.start();
    }

    void acompanhar(UUID id) {
        aguardando.add(id);
    }

    void concluir(List<AtualizacaoStatus> atualizacoes) {
        for (AtualizacaoStatus atualizacao : atualizacoes) {
            publicar(atualizacao);
        }
        consultando = false;
    }

    private Timer criarTimer() {
        Timer agendador = new Timer(INTERVALO_MS, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                consultarPendentes();
            }
        });
        agendador.setInitialDelay(INTERVALO_MS);
        return agendador;
    }

    private void consultarPendentes() {
        if (consultando || aguardando.isEmpty()) {
            return;
        }
        consultando = true;
        List<UUID> ids = new ArrayList<UUID>(aguardando);
        new ConsultaStatusWorker(cliente, ids, this).execute();
    }

    private void publicar(AtualizacaoStatus atualizacao) {
        if (atualizacao.getStatus() == null) {
            return;
        }
        janela.atualizarStatus(atualizacao.getId(), atualizacao.getStatus());
        if (ehFinal(atualizacao.getStatus())) {
            aguardando.remove(atualizacao.getId());
        }
    }

    private boolean ehFinal(String status) {
        return "SUCESSO".equals(status) || "FALHA".equals(status);
    }
}
