package com.pdv.pedidos.service;

import com.pdv.pedidos.domain.Pedido;
import com.pdv.pedidos.dto.response.PedidoAceitoResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PedidoService.class);
    private static final String MENSAGEM_ACEITE =
            "Pedido recebido e sera processado de forma assincrona";

    public PedidoAceitoResponse receberPedid(Pedido pedido) {
        LOGGER.info("Pedido recebido. id={}", pedido.getId());
        return new PedidoAceitoResponse(pedido.getId(), MENSAGEM_ACEITE);
    }
}