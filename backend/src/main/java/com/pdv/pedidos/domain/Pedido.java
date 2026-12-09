package com.pdv.pedidos.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Pedido {

    private final UUID id;
    private final String produto;
    private final int quantidade;
    private final LocalDateTime dataCriacao;

    public Pedido(UUID id, String produto, int quantidade, LocalDateTime dataCriacao) {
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