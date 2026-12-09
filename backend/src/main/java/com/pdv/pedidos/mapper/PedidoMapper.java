package com.pdv.pedidos.mapper;

import com.pdv.pedidos.domain.Pedido;
import com.pdv.pedidos.dto.request.PedidoRequest;

public final class PedidoMapper {

    private PedidoMapper() {
    }

    public static Pedido toDomain(PedidoRequest request) {
        return new Pedido(
                request.getId(),
                request.getProduto(),
                request.getQuantidade(),
                request.getDataCriacao());
    }
}