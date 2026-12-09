package com.pdv.pedidos.desktop.ui;

import com.pdv.pedidos.desktop.client.ClientePedidos;
import com.pdv.pedidos.desktop.client.MensagensRede;
import com.pdv.pedidos.desktop.client.ResultadoEnvio;
import com.pdv.pedidos.desktop.model.PedidoEnvio;

import javax.swing.SwingWorker;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

final class EnvioPedidoWorker extends SwingWorker<ResultadoEnvio, Void> {

    private final ClientePedidos cliente;
    private final PedidoEnvio pedido;
    private final JanelaPedidos janela;

    EnvioPedidoWorker(ClientePedidos cliente, PedidoEnvio pedido, JanelaPedidos janela) {
        this.cliente = cliente;
        this.pedido = pedido;
        this.janela = janela;
    }

    @Override
    protected ResultadoEnvio doInBackground() {
        try {
            return cliente.enviar(pedido);
        } catch (IOException ex) {
            return ResultadoEnvio.falha(ex.getMessage());
        }
    }

    @Override
    protected void done() {
        aplicar(lerResultado());
    }

    private void aplicar(ResultadoEnvio resultado) {
        if (resultado.isAceito()) {
            janela.registrarEnvioAceito(pedido);
            return;
        }
        janela.mostrarErro(resultado.getMensagem());
    }

    private ResultadoEnvio lerResultado() {
        try {
            return get();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return ResultadoEnvio.falha("Envio interrompido");
        } catch (ExecutionException ex) {
            return ResultadoEnvio.falha(mensagem(ex));
        }
    }

    private String mensagem(ExecutionException ex) {
        if (ex.getCause() != null && ex.getCause().getMessage() != null) {
            return ex.getCause().getMessage();
        }
        return MensagensRede.OFFLINE;
    }
}
