package com.pdv.pedidos.controller;

import com.pdv.pedidos.domain.Pedido;
import com.pdv.pedidos.dto.request.PedidoRequest;
import com.pdv.pedidos.dto.response.PedidoAceitoResponse;
import com.pdv.pedidos.mapper.PedidoMapper;
import com.pdv.pedidos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoAceitoResponse> criar(@Valid @RequestBody PedidoRequest request) {
        Pedido pedido = PedidoMapper.toDomain(request);
        PedidoAceitoResponse response = pedidoService.receberPedid(pedido);
        return ResponseEntity.accepted().body(response);
    }
}