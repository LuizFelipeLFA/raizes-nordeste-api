package com.lipao.trabalhobackend.service;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class PagamentoServiceMock {

    public String processarPagamento(Double valorTotal) {

        System.out.println("Iniciando comunicação com o Gateway de Pagamento...");

        if (valorTotal > 500.0) {
            throw new RuntimeException("Pagamento recusado pelo Gateway simulado. Saldo insuficiente.");
        }

        return UUID.randomUUID().toString();
    }
}