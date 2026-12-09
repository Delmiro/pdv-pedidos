package com.pdv.pedidos.service;

import com.pdv.pedidos.config.FilasProperties;
import com.pdv.pedidos.domain.Pedido;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PedidoPublisherTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private FilasProperties filasProperties;

    @InjectMocks
    private PedidoPublisher pedidoPublisher;

    @Test
    void devePublicarPedidoNaFilaEntradaquandoPublicarForChamado() {
        String filaEntrada = "pedidos.entrada.diego";
        UUID id = UUID.fromString("11111111-1111-1111-1111-111111111111");
        Pedido pedido = new Pedido(id, "cafe", 2, LocalDateTime.of(2026, 12, 9, 10, 0));
        when(filasProperties.getEntrada()).thenReturn(filaEntrada);
        pedidoPublisher.publicar(pedido);
        verify(rabbitTemplate).convertAndSend(filaEntrada, pedido);
    }
    
}