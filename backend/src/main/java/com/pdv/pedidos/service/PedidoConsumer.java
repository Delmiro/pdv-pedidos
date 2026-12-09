package com.pdv.pedidos.service;

import com.pdv.pedidos.domain.Pedido;
import com.pdv.pedidos.domain.StatusPedido;
import com.pdv.pedidos.exception.ExcecaoDeProcessamento;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class PedidoConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(PedidoConsumer.class);
    private static final int TAXA_FALHA_PERCENTUAL = 20;
    private static final String MENSAGEM_FALHA = "Falha simulada no processamento";

    private final PedidoStatusStore statusStore;
    private final StatusPublisher statusPublisher;
    private final Random random = new Random();

    public PedidoConsumer(PedidoStatusStore statusStore, StatusPublisher statusPublisher) {
        this.statusStore = statusStore;
        this.statusPublisher = statusPublisher;
    }

    @RabbitListener(queues = "${pedidos.filas.entrada}")
    public void processar(Pedido pedido) {
        UUID id = pedido.getId();
        LOGGER.info("Inicio do processamento. id={}", id);
        statusStore.atualizar(id, "PROCESSANDO");
        aguardarProcessamento();
        if (simulaFalha()) {
            registrarFalha(id);
            throw new ExcecaoDeProcessamento(MENSAGEM_FALHA);
        }
        registrarSucesso(id);
    }

    private void registrarSucesso(UUID id) {
        statusStore.atualizar(id, "SUCESSO");
        statusPublisher.publicarSucesso(StatusPedido.sucesso(id));
        LOGGER.info("Fim do processamento. id={}", id);
    }

    private void registrarFalha(UUID id) {
        statusStore.atualizar(id, "FALHA");
        statusPublisher.publicaFalha(StatusPedido.falha(id, MENSAGEM_FALHA));
        LOGGER.info("Fim do processamento com falha. id={}", id);
    }

    private void aguardarProcessamento() {
        int millis = 1000 + random.nextInt(2001);
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new ExcecaoDeProcessamento("Processamento interrompido");
        }
    }

    private boolean simulaFalha() {
        return random.nextInt(100) < TAXA_FALHA_PERCENTUAL;
    }
}