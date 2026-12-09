package com.pdv.pedidos.desktop.client;

public final class ResultadoEnvio {

    private final boolean aceito;
    private final String mensagem;

    private ResultadoEnvio(boolean aceito, String mensagem) {
        this.aceito = aceito;
        this.mensagem = mensagem;
    }

    public static ResultadoEnvio aceito() {
        return new ResultadoEnvio(true, null);
    }

    public static ResultadoEnvio falha(String mensagem) {
        return new ResultadoEnvio(false, mensagem);
    }

    public boolean isAceito() {
        return aceito;
    }

    public String getMensagem() {
        return mensagem;
    }
}
