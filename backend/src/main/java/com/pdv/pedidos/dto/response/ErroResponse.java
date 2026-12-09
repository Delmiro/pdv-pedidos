package com.pdv.pedidos.dto.response;

public class ErroResponse {

    private final String erro;

    public ErroResponse(String erro) {
        this.erro = erro;
    }

    public String getErro() {
        return erro;
    }
}