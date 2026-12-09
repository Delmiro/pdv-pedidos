package com.pdv.pedidos.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.UUID;

public class Pedido {

    private final UUID id;
    private final String produto;
    private final int quantidade;
    private final LocalDateTime dataCriacao;

    @JsonCreator
    public Pedido(
            @JsonProperty("id") UUID id,
            @JsonProperty("produto") String produto,
            @JsonProperty("quantidade") int quantidade,
            @JsonProperty("dataCriacao") LocalDateTime dataCriacao) {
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