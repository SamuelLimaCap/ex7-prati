package exercicios.models;

import java.math.BigDecimal;

public class FormaPagamentoBoleto extends FormaPagamento{
    private String codigoBoleto = "";

    public FormaPagamentoBoleto(String codigoBoleto) {
        this.codigoBoleto = codigoBoleto;
    }

    @Override
    public void processarPagamento(BigDecimal valor) {

        if (codigoBoleto!= null && codigoBoleto.isBlank()) {
            throw new PagamentoInvalidoException("Boleto inválido");
        }
        PROCESSO = PROCESSO_PAGAMENTO.PROCESSANDO;

        System.out.println("Processando pagamento");

        PROCESSO = PROCESSO_PAGAMENTO.PAGO;
    }
}
