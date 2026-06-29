package com.lipao.trabalhobackend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ItemPedidoRequestDTO {
    @Schema(description = "ID do produto", example = "2")
    @NotNull(message = "O produto é obrigatório.")
    private Long produtoId;

    @Schema(description = "Quantidade solicitada", example = "3")
    @NotNull(message = "A quantidade é obrigatória.")
    @Min(value = 1, message = "A quantidade deve ser maior que zero.")
    private Integer quantidade;
}