package com.pdv.pedidos.desktop.client;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

final class ConfiguracaoApi {

    private static final String BASE_PADRAO = "http://localhost:8080";

    private ConfiguracaoApi() {
    }

    static String urlPedidos() {
        return semBarraFinal(carregarBase()) + "/api/pedidos";
    }

    private static String carregarBase() {
        try (InputStream entrada = ConfiguracaoApi.class.getResourceAsStream("/config.properties")) {
            return lerBase(entrada);
        } catch (IOException ex) {
            return BASE_PADRAO;
        }
    }

    private static String lerBase(InputStream entrada) throws IOException {
        if (entrada == null) {
            return BASE_PADRAO;
        }
        Properties propriedades = new Properties();
        propriedades.load(entrada);
        String base = propriedades.getProperty("api.baseUrl", "").trim();
        if (base.isEmpty()) {
            return BASE_PADRAO;
        }
        return base;
    }

    private static String semBarraFinal(String base) {
        if (base.endsWith("/")) {
            return base.substring(0, base.length() - 1);
        }
        return base;
    }
}
