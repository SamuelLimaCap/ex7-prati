package exercicios.models;

import java.math.BigDecimal;

public class FormaPagamentoPix extends FormaPagamento{
    public String codigoCopiaCola;

    public FormaPagamentoPix(String codigoCopiaCola) {
        this.codigoCopiaCola = codigoCopiaCola;
    }

    @Override
    public void processarPagamento(BigDecimal valor) {

        if (codigoCopiaCola!= null && codigoCopiaCola.isBlank()) {
            throw new PagamentoInvalidoException("código Pix inválido");
        }
        PROCESSO = PROCESSO_PAGAMENTO.PROCESSANDO;

        System.out.println("Processando pagamento");

        PROCESSO = PROCESSO_PAGAMENTO.PAGO;
    }
}
