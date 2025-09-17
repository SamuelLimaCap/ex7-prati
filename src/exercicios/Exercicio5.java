package exercicios;

import exercicios.models.*;

import java.math.BigDecimal;
import java.util.List;

public class Exercicio5 implements Exercicio {
    @Override
    public void executar() {
        System.out.println("Executando exercicio 5");
        List<FormaPagamento> formaPagamentos = List.of(
                new FormaPagamentoCartaoCredito("1029393029320"),
                new FormaPagamentoCartaoCredito(""),
                new FormaPagamentoCartaoCredito(null),
                new FormaPagamentoBoleto("1019203903939303"),
                new FormaPagamentoBoleto(""),
                new FormaPagamentoBoleto(null),
                new FormaPagamentoPix("bdmc.bancocentral.gov.br?jfksljfalsfjkahfakshfsjkalhfahfj"),
                new FormaPagamentoPix(""),
                new FormaPagamentoPix(null)
        );

        formaPagamentos.forEach(formaPagamento -> {
            try {
                formaPagamento.processarPagamento(BigDecimal.valueOf(200.00));
            } catch (PagamentoInvalidoException e) {
                System.out.println(e.getMessage());
            } finally {

                var sit_pagamento = formaPagamento.validarPagamento();
                System.out.println("situação pagamento " + sit_pagamento.toString());
            }
        });

    }
}
