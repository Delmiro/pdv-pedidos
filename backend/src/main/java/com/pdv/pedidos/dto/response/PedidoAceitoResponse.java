package com.pdv.pedidos.dto.response;

import java.util.UUID;

public class PedidoAceitoResponse {

    private final UUID id;
    private final String mensagem;

    public PedidoAceitoResponse(UUID id, String mensagem) {
        this.id = id;
        this.mensagem = mensagem;
    }

    public UUID getId() {
        return id;
    }

    public String getMensagem() {
        return mensagem;
    }
}