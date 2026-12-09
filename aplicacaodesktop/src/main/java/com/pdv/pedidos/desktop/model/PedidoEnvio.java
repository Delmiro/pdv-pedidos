package com.pdv.pedidos.desktop.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class PedidoEnvio {

    private final UUID id;
    private final String produto;
    private final int quantidade;
    private final LocalDateTime dataCriacao;

    public PedidoEnvio(UUID id, String produto, int quantidade, LocalDateTime dataCriacao) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.dataCriacao = dataCriacao;
    }

    public UUID getId() {
        return id;
    }

    public String getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
}
