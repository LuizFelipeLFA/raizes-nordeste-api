package com.lipao.trabalhobackend.dto;

import com.lipao.trabalhobackend.domain.CanalPedido;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class PedidoRequestDTO {
    @Schema(description = "Identificador do usuário que realiza o pedido", example = "1")
    @NotNull(message = "O usuário é obrigatório.")
    private Long usuarioId;

    @Schema(description = "Canal onde o pedido foi realizado", example = "APP")
    @NotNull(message = "O canal do pedido é obrigatório.")
    private CanalPedido canalPedido;

    @Schema(description = "Lista de itens do pedido")
    @NotEmpty(message = "O pedido deve possuir ao menos um item.")
    @Valid
    private List<ItemPedidoRequestDTO> itens;
}