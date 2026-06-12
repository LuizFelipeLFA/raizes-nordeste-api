package com.lipao.trabalhobackend.config;

import com.lipao.trabalhobackend.domain.Produto;
import com.lipao.trabalhobackend.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class TestConfig implements CommandLineRunner {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Override
    public void run(String... args) throws Exception {
        if (produtoRepository.count() == 0) {

            Produto p1 = new Produto();
            p1.setNome("Cuscuz com Carne de Sol e Queijo");
            p1.setPrecoBase(18.50);
            p1.setQuantidadeEstoque(50);

            Produto p2 = new Produto();
            p2.setNome("Tapioca de Frango com Catupiry");
            p2.setPrecoBase(15.00);
            p2.setQuantidadeEstoque(30);

            Produto p3 = new Produto();
            p3.setNome("Baião de Dois (Porção Individual)");
            p3.setPrecoBase(25.90);
            p3.setQuantidadeEstoque(20);

            Produto p4 = new Produto();
            p4.setNome("Suco de Cajá");
            p4.setPrecoBase(8.00);
            p4.setQuantidadeEstoque(100);

            produtoRepository.saveAll(Arrays.asList(p1, p2, p3, p4));

            System.out.println("Seed de Produtos executado com sucesso!");
        }
    }
}