package com.pdv.pedidos.controller;

import com.pdv.pedidos.domain.Pedido;
import com.pdv.pedidos.dto.request.PedidoRequest;
import com.pdv.pedidos.dto.response.PedidoAceitoResponse;
import com.pdv.pedidos.mapper.PedidoMapper;
import com.pdv.pedidos.service.PedidoService;
import com.pdv.pedidos.service.PedidoStatusStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoStatusStore statusStore;

    public PedidoController(PedidoService pedidoService, PedidoStatusStore statusStore) {
        this.pedidoService = pedidoService;
        this.statusStore = statusStore;
    }

    @PostMapping
    public ResponseEntity<PedidoAceitoResponse> criar(@Valid @RequestBody PedidoRequest request) {
        Pedido pedido = PedidoMapper.toDomain(request);
        PedidoAceitoResponse response = pedidoService.receberPedid(pedido);
        return ResponseEntity.accepted().body(response);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<Map<String, Object>> status(@PathVariable UUID id) {
        return statusStore.buscar(id)
                .map(status -> ResponseEntity.ok(corpoStatus(id, status)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private Map<String, Object> corpoStatus(UUID id, String status) {
        Map<String, Object> corpo = new HashMap<String, Object>();
        corpo.put("id", id);
        corpo.put("status", status);
        return corpo;
    }
}