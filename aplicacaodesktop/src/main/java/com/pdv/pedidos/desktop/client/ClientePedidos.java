package com.pdv.pedidos.desktop.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.pdv.pedidos.desktop.model.PedidoEnvio;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Optional;
import java.util.UUID;

public class ClientePedidos {

    private static final int TIMEOUT_MS = 8000;

    private final ObjectMapper mapper;
    private final String url;

    public ClientePedidos() {
        this(ConfiguracaoApi.urlPedidos());
    }

    ClientePedidos(String url) {
        this.url = url;
        this.mapper = criarMapper();
    }

    public ResultadoEnvio enviar(PedidoEnvio pedido) throws IOException {
        try {
            return postar(pedido);
        } catch (IOException ex) {
            throw MensagensRede.traduzir(ex);
        }
    }

    public Optional<String> consultarStatus(UUID id) throws IOException {
        try {
            return consultar(id);
        } catch (IOException ex) {
            throw MensagensRede.traduzir(ex);
        }
    }

    private ResultadoEnvio postar(PedidoEnvio pedido) throws IOException {
        HttpURLConnection conexao = abrir(pedido);
        try {
            return interpretar(conexao);
        } finally {
            conexao.disconnect();
        }
    }

    private Optional<String> consultar(UUID id) throws IOException {
        HttpURLConnection conexao = abrirConsulta(id);
        try {
            return lerStatus(conexao);
        } finally {
            conexao.disconnect();
        }
    }

    private HttpURLConnection abrir(PedidoEnvio pedido) throws IOException {
        HttpURLConnection conexao = conectar(url);
        conexao.setRequestMethod("POST");
        conexao.setDoOutput(true);
        conexao.setRequestProperty("Content-Type", "application/json");
        escrever(conexao, pedido);
        return conexao;
    }

    private HttpURLConnection abrirConsulta(UUID id) throws IOException {
        HttpURLConnection conexao = conectar(url + "/status/" + id);
        conexao.setRequestMethod("GET");
        return conexao;
    }

    private HttpURLConnection conectar(String destino) throws IOException {
        HttpURLConnection conexao = (HttpURLConnection) new URL(destino).openConnection();
        conexao.setConnectTimeout(TIMEOUT_MS);
        conexao.setReadTimeout(TIMEOUT_MS);
        conexao.setRequestProperty("Accept", "application/json");
        return conexao;
    }

    private Optional<String> lerStatus(HttpURLConnection conexao) throws IOException {
        int codigo = conexao.getResponseCode();
        if (codigo == HttpURLConnection.HTTP_NOT_FOUND) {
            return Optional.empty();
        }
        if (codigo != HttpURLConnection.HTTP_OK) {
            throw new IOException("Falha ao consultar status");
        }
        return Optional.of(lerCorpoStatus(conexao));
    }

    private String lerCorpoStatus(HttpURLConnection conexao) throws IOException {
        try (InputStream entrada = conexao.getInputStream()) {
            CorpoStatus corpo = lerJson(entrada, CorpoStatus.class);
            if (corpo.getStatus() == null || corpo.getStatus().trim().isEmpty()) {
                throw MensagensRede.jsonInvalido(new IOException("Status ausente"));
            }
            return corpo.getStatus();
        }
    }

    private <T> T lerJson(InputStream entrada, Class<T> tipo) throws IOException {
        try {
            return mapper.readValue(entrada, tipo);
        } catch (JsonProcessingException ex) {
            throw MensagensRede.jsonInvalido(ex);
        }
    }

    private void escrever(HttpURLConnection conexao, PedidoEnvio pedido) throws IOException {
        try (OutputStream saida = conexao.getOutputStream()) {
            mapper.writeValue(saida, pedido);
        }
    }

    private ResultadoEnvio interpretar(HttpURLConnection conexao) throws IOException {
        int status = conexao.getResponseCode();
        if (status == HttpURLConnection.HTTP_ACCEPTED) {
            return ResultadoEnvio.aceito();
        }
        if (status == HttpURLConnection.HTTP_BAD_REQUEST) {
            return ResultadoEnvio.falha(lerErro(conexao));
        }
        return ResultadoEnvio.falha("Falha ao enviar pedido");
    }

    private String lerErro(HttpURLConnection conexao) throws IOException {
        InputStream fluxo = conexao.getErrorStream();
        if (fluxo == null) {
            throw MensagensRede.jsonInvalido(new IOException("Corpo vazio"));
        }
        try (InputStream entrada = fluxo) {
            return mensagem(lerJson(entrada, CorpoErro.class));
        }
    }

    private String mensagem(CorpoErro corpo) {
        if (corpo.getErro() == null || corpo.getErro().trim().isEmpty()) {
            return "Dados invalidos";
        }
        return corpo.getErro();
    }

    private ObjectMapper criarMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        return objectMapper;
    }
}
