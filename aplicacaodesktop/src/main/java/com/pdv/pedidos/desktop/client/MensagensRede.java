package com.pdv.pedidos.desktop.client;

import java.io.IOException;
import java.net.SocketTimeoutException;

public final class MensagensRede {

    public static final String OFFLINE = "Nao foi possivel conectar ao backend";
    public static final String TIMEOUT = "Tempo esgotado ao falar com o backend";
    public static final String JSON_INVALIDO = "Resposta invalida do backend";

    private MensagensRede() {
    }

    static IOException traduzir(IOException ex) {
        if (ex instanceof SocketTimeoutException) {
            return new IOException(TIMEOUT, ex);
        }
        if (jaTraduzida(ex)) {
            return ex;
        }
        return new IOException(OFFLINE, ex);
    }

    static IOException jsonInvalido(IOException ex) {
        return new IOException(JSON_INVALIDO, ex);
    }

    private static boolean jaTraduzida(IOException ex) {
        return JSON_INVALIDO.equals(ex.getMessage()) || TIMEOUT.equals(ex.getMessage());
    }
}
