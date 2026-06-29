package com.lipao.trabalhobackend.controller;

import com.lipao.trabalhobackend.domain.Pedido;
import com.lipao.trabalhobackend.dto.PedidoRequestDTO;
import com.lipao.trabalhobackend.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Pedidos",
        description = "Operações relacionadas aos pedidos multicanais."
)

@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Operation(
            summary = "Criar pedido",
            description = "Cria um novo pedido, valida estoque, processa o pagamento simulado e retorna o pedido criado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Pedido criado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Usuário não autenticado"),
            @ApiResponse(responseCode = "409", description = "Regra de negócio violada"),
            @ApiResponse(responseCode = "422", description = "Erro de validação")
    })

    // Mapeia chamadas POST para criacao de recursos e retorna o status 201
    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@Valid @RequestBody PedidoRequestDTO dto) {
        Pedido novoPedido = pedidoService.criarPedido(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }
}