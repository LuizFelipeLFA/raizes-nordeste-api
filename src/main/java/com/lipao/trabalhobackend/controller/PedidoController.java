package com.lipao.trabalhobackend.controller;

import com.lipao.trabalhobackend.domain.Pedido;
import com.lipao.trabalhobackend.dto.PedidoRequestDTO;
import com.lipao.trabalhobackend.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // Mapeia chamadas POST para criacao de recursos e retorna o status 201
    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody PedidoRequestDTO dto) {
        Pedido novoPedido = pedidoService.criarPedido(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }
}