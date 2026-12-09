package com.pdv.pedidos.service;

import com.pdv.pedidos.config.FilasProperties;
import com.pdv.pedidos.domain.StatusPedido;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class StatusPublisher {

    private static final Logger LOGGER = LoggerFactory.getLogger(StatusPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final FilasProperties filasProperties;

    public StatusPublisher(RabbitTemplate rabbitTemplate, FilasProperties filasProperties) {
        this.rabbitTemplate = rabbitTemplate;
        this.filasProperties = filasProperties;
    }

    public void publicarSucesso(StatusPedido status) {
        LOGGER.info("Publicando status sucessoo. idPedido={} ", status.getIdPedido());
        rabbitTemplate.convertAndSend(filasProperties.getStatusSucesso(), status);
    }

    public void publicaFalha(StatusPedido status) {
        LOGGER.info("publicando status falha. idPedido= {} ", status.getIdPedido());
        rabbitTemplate.convertAndSend(filasProperties.getStatusFalha(), status);
    }
}