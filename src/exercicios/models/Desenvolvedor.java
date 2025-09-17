package exercicios.models;

import java.math.BigDecimal;

public class Desenvolvedor extends Funcionario{

    public Desenvolvedor(String nome, BigDecimal salario) {
        super(nome, salario);
        type = "desenvolvedor";
    }

    @Override
    public BigDecimal calcularBonus() {
        return salario.multiply(BigDecimal.valueOf(0.1));
    }
}
