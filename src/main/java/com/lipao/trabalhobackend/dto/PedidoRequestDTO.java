package com.lipao.trabalhobackend.dto;

import com.lipao.trabalhobackend.domain.CanalPedido;
import lombok.Data;
import java.util.List;

@Data
public class PedidoRequestDTO {
    private Long usuarioId;
    private CanalPedido canalPedido;
    private List<ItemPedidoRequestDTO> itens;
}