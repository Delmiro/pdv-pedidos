package com.pdv.pedidos.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class StatusPedido {

    private UUID idPedido;
    private String status;
    private LocalDateTime dataProcessamento;
    private String mensagemErro;

    public StatusPedido() {
    }

    public static StatusPedido sucesso(UUID idPedido) {
        StatusPedido statusPedido = new StatusPedido();
        statusPedido.idPedido = idPedido;
        statusPedido.status = "SUCESSO";
        statusPedido.dataProcessamento = LocalDateTime.now();
        return statusPedido;
    }

    public static StatusPedido falha(UUID idPedido, String mensagemErro) {
        StatusPedido statusPedido = new StatusPedido();
        statusPedido.idPedido = idPedido;
        statusPedido.status = "FALHA";
        statusPedido.dataProcessamento = LocalDateTime.now();
        statusPedido.mensagemErro = mensagemErro;
        return statusPedido;
    }

    public UUID getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(UUID idPedido) {
        this.idPedido = idPedido;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDataProcessamento() {
        return dataProcessamento;
    }

    public void setDataProcessamento(LocalDateTime dataProcessamento) {
        this.dataProcessamento = dataProcessamento;
    }

    public String getMensagemErro() {
        return mensagemErro;
    }

    public void setMensagemErro(String mensagemErro) {
        this.mensagemErro = mensagemErro;
    }
}