package com.pdv.pedidos.dto.request;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public class PedidoRequest {

    @NotNull
    private UUID id;

    @NotBlank(message = "produto nao pode ser vazio")
    private String produto;

    @Min(value = 1, message = "quantidade deve ser maior que zero")
    private int quantidade;

    @NotNull
    private LocalDateTime dataCriacao;

    public PedidoRequest() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}