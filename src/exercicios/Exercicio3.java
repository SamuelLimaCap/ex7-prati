package exercicios;

import exercicios.models.Desenvolvedor;
import exercicios.models.Funcionario;
import exercicios.models.Gerente;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Exercicio3 implements Exercicio {

    @Override
    public void executar() {
        System.out.println("Executando exercicio 3");
        SoutUtils.Divider();

        List<Funcionario> funcionarios = List.of(
                new Desenvolvedor("jaques", BigDecimal.valueOf(1200.00)),
                new Desenvolvedor("Codifica edu", BigDecimal.valueOf(2200.00)),
                new Gerente("meu patrão",  BigDecimal.valueOf(10200.00))
        );

        funcionarios.forEach(f -> System.out.println(f.getType() + ": " + f.calcularBonus().toString()));
        SoutUtils.Divider();
    }
}
