package exercicios.models;

import java.math.BigDecimal;

public class FormaPagamentoCartaoCredito extends FormaPagamento {
    private String numeroCartao;

    public FormaPagamentoCartaoCredito(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        if (numeroCartao != null && numeroCartao.isBlank()) {
            throw new PagamentoInvalidoException("Cartão inválido");
        }
        PROCESSO = PROCESSO_PAGAMENTO.PROCESSANDO;

        System.out.println("Processando pagamento");

        PROCESSO = PROCESSO_PAGAMENTO.PAGO;


    }
}
