package com.pdv.pedidos.desktop.ui;

import java.util.UUID;

final class AtualizacaoStatus {

    private final UUID id;
    private final String status;

    AtualizacaoStatus(UUID id, String status) {
        this.id = id;
        this.status = status;
    }

    UUID getId() {
        return id;
    }

    String getStatus() {
        return status;
    }
}
