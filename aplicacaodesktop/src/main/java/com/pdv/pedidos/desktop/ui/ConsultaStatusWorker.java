package com.pdv.pedidos.desktop.ui;

import com.pdv.pedidos.desktop.client.ClientePedidos;

import javax.swing.SwingWorker;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

final class ConsultaStatusWorker extends SwingWorker<List<AtualizacaoStatus>, Void> {

    private final ClientePedidos cliente;
    private final List<UUID> ids;
    private final MonitorStatus monitor;
    private String falhaRede;

    ConsultaStatusWorker(ClientePedidos cliente, List<UUID> ids, MonitorStatus monitor) {
        this.cliente = cliente;
        this.ids = ids;
        this.monitor = monitor;
    }

    @Override
    protected List<AtualizacaoStatus> doInBackground() {
        List<AtualizacaoStatus> atualizacoes = new ArrayList<AtualizacaoStatus>();
        for (UUID id : ids) {
            atualizacoes.add(consultar(id));
        }
        return atualizacoes;
    }

    @Override
    protected void done() {
        monitor.concluir(lerResultado(), falhaRede);
    }

    private AtualizacaoStatus consultar(UUID id) {
        try {
            return new AtualizacaoStatus(id, cliente.consultarStatus(id).orElse(null));
        } catch (IOException ex) {
            falhaRede = ex.getMessage();
            return new AtualizacaoStatus(id, null);
        }
    }

    private List<AtualizacaoStatus> lerResultado() {
        try {
            return get();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return Collections.emptyList();
        } catch (ExecutionException ex) {
            return Collections.emptyList();
        }
    }
}
