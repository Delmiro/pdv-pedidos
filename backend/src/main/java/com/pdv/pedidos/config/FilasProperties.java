package com.pdv.pedidos.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "pedidos.filas")
public class FilasProperties {

    private String entrada;
    private String entradaDlq;
    private String statusSucesso;
    private String statusFalha;

    public String getEntrada() {
        return entrada;
    }

    public void setEntrada(String entrada) {
        this.entrada = entrada;
    }

    public String getEntradaDlq() {
        return entradaDlq;
    }

    public void setEntradaDlq(String entradaDlq) {
        this.entradaDlq = entradaDlq;
    }

    public String getStatusSucesso() {
        return statusSucesso;
    }

    public void setStatusSucesso(String statusSucesso) {
        this.statusSucesso = statusSucesso;
    }

    public String getStatusFalha() {
        return statusFalha;
    }

    public void setStatusFalha(String statusFalha) {
        this.statusFalha = statusFalha;
    }
}