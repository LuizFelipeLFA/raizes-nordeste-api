package com.lipao.trabalhobackend.repository;

import com.lipao.trabalhobackend.domain.CanalPedido;
import com.lipao.trabalhobackend.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByCanalPedido(CanalPedido canalPedido);
}