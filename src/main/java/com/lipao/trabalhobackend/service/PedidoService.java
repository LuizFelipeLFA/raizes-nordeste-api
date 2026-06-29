package com.lipao.trabalhobackend.service;

import com.lipao.trabalhobackend.domain.*;
import com.lipao.trabalhobackend.dto.ItemPedidoRequestDTO;
import com.lipao.trabalhobackend.dto.PedidoRequestDTO;
import com.lipao.trabalhobackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private ProdutoRepository produtoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PagamentoServiceMock pagamentoService;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listarPedidos(CanalPedido canalPedido) {
        if (canalPedido != null) {
            return pedidoRepository.findByCanalPedido(canalPedido);
        }
        return pedidoRepository.findAll();
    }


    @Transactional
    public Pedido criarPedido(PedidoRequestDTO dto) {

        // Busca o utilizador
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Utilizador não encontrado"));

        // Inicia o Pedido
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setCanalPedido(dto.getCanalPedido());
        pedido.setStatusPedido(StatusPedido.AGUARDANDO_PAGAMENTO);

        double valorTotal = 0.0;

        // Processa os itens e valida as regras de negócio
        for (ItemPedidoRequestDTO itemDto : dto.getItens()) {
            Produto produto = produtoRepository.findById(itemDto.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            // Validação de Stock
            if (produto.getQuantidadeEstoque() < itemDto.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente para o produto: " + produto.getNome());
            }

            // Deduz o stock da base de dados
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - itemDto.getQuantidade());
            produtoRepository.save(produto);

            // Associa o item ao pedido
            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setProduto(produto);
            itemPedido.setQuantidade(itemDto.getQuantidade());
            itemPedido.setPrecoUnitario(produto.getPrecoBase());
            itemPedido.setPedido(pedido);

            pedido.getItens().add(itemPedido);
            valorTotal += (produto.getPrecoBase() * itemDto.getQuantidade());
        }

        pedido.setValorTotal(valorTotal);

        // Grava o pedido inicialmente na base de dados
        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        // Chamada Simulada de Pagamento (Mock Transacional)
        try {
            String transacaoId = pagamentoService.processarPagamento(valorTotal);

            // Se o mock não der erro, altera o status
            pedidoSalvo.setStatusPedido(StatusPedido.EM_PREPARO);
            System.out.println("Pagamento Aprovado! ID Transação: " + transacaoId);

        } catch (Exception e) {
            // Se o mock recusar, altera para cancelado e repassam o erro
            pedidoSalvo.setStatusPedido(StatusPedido.CANCELADO);
            pedidoRepository.save(pedidoSalvo);
            throw new RuntimeException("Erro no processamento do pagamento: " + e.getMessage());
        }

        return pedidoRepository.save(pedidoSalvo);
    }
}