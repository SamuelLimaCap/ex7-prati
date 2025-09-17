package exercicios;

import exercicios.models.ProdutoEx2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Exercicio2 implements Exercicio {
    @Override
    public void executar() {
        System.out.println("Executando exercicio 2");
        var produto = new ProdutoEx2("batata", 44.5, 1);

        List<Consumer<ProdutoEx2>> consumer = new ArrayList<>();
        consumer.add((p) -> p.aplicarDesconto(50.0));
        consumer.add(p -> p.aplicarDesconto(51.0));
        consumer.add(p -> p.aplicarDesconto(00.0));
        consumer.add(p -> p.aplicarDesconto(-11.0));

        consumer.forEach(c -> {
            try {
                System.out.println(produto);
                c.accept(produto);
                System.out.println(produto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            SoutUtils.Divider();
        });
    }
}
