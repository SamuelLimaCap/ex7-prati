package exercicios.models;

import java.math.BigDecimal;

public class Funcionario {
    protected String nome;
    protected BigDecimal salario;
    protected String type = "funcionario";

    public Funcionario(String nome, BigDecimal salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null) throw new IllegalArgumentException("Nome não pode ser nulo");
        this.nome = nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        if (salario == null || salario.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Salário não pode ser nulo ou abaixo de 0");
        this.salario = salario;
    }

    public String getType() {
        return type;
    }

    public BigDecimal calcularBonus() {
        return BigDecimal.ZERO;
    }
}
