package exercicios.models;

import java.math.BigDecimal;

public abstract class FormaPagamento {
    protected PROCESSO_PAGAMENTO PROCESSO = PROCESSO_PAGAMENTO.FALTA_PAGAR;


    public PROCESSO_PAGAMENTO validarPagamento() {
        return PROCESSO;
    }

    public abstract void processarPagamento(BigDecimal valor);


}
