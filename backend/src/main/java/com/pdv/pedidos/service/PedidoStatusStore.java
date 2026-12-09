package com.pdv.pedidos.service;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PedidoStatusStore {

    private final Map<UUID, String> statusPorId = new ConcurrentHashMap<UUID, String>();

    public void atualizar(UUID id, String status) {
        statusPorId.put(id, status);
    }

    public Optional<String> buscar(UUID id) {
        return Optional.ofNullable(statusPorId.get(id));
    }
}