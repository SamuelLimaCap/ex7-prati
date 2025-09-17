package exercicios.models.exSeven;

import java.math.BigDecimal;
import java.util.Objects;

public class FuncionarioEntity extends Entity{
    protected String nome;
    protected BigDecimal salario;
    protected String type = "funcionario";

    public FuncionarioEntity(String nome, BigDecimal salario) {
        super(null);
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


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FuncionarioEntity that)) return false;
        return Objects.equals(nome, that.nome) && Objects.equals(salario, that.salario) && Objects.equals(type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, salario, type);
    }
}
