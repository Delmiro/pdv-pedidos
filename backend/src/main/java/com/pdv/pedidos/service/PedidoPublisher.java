package com.pdv.pedidos.service;

import com.pdv.pedidos.config.FilasProperties;
import com.pdv.pedidos.domain.Pedido;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PedidoPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final FilasProperties filasProperties;

    public PedidoPublisher(RabbitTemplate rabbitTemplate, FilasProperties filasProperties) {
        this.rabbitTemplate = rabbitTemplate;
        this.filasProperties = filasProperties;
    }

    public void publicar(Pedido pedido) {
        rabbitTemplate.convertAndSend(filasProperties.getEntrada(), pedido);
    }
}