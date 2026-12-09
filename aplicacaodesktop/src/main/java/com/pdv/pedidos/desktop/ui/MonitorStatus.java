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
    private boolean avisouFalha;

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

    void concluir(List<AtualizacaoStatus> atualizacoes, String falha) {
        boolean atualizou = false;
        for (AtualizacaoStatus atualizacao : atualizacoes) {
            atualizou = publicar(atualizacao) || atualizou;
        }
        avisarSePreciso(atualizou, falha);
        consultando = false;
    }

    private void avisarSePreciso(boolean atualizou, String falha) {
        if (atualizou) {
            avisouFalha = false;
            return;
        }
        if (falha == null || avisouFalha) {
            return;
        }
        avisouFalha = true;
        janela.mostrarErro(falha);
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

    private boolean publicar(AtualizacaoStatus atualizacao) {
        if (atualizacao.getStatus() == null) {
            return false;
        }
        janela.atualizarStatus(atualizacao.getId(), atualizacao.getStatus());
        if (ehFinal(atualizacao.getStatus())) {
            aguardando.remove(atualizacao.getId());
        }
        return true;
    }

    private boolean ehFinal(String status) {
        return "SUCESSO".equals(status) || "FALHA".equals(status);
    }
}
