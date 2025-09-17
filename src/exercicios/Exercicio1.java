package exercicios;

import exercicios.models.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;


public class Exercicio1 implements Exercicio {

    @Override
    public void executar() {
        System.out.println("Executando exercicio 1");
        SoutUtils.Divider();
        var produto = new Produto("batata", 44.5, 1);
        List<Consumer<Produto>> scripts = new ArrayList<>();

        scripts.add((x) -> x.setPreco(-1));
        scripts.add((x) -> x.setPreco(0));
        scripts.add((x) -> x.setPreco(1));
        scripts.add((x) -> x.setQuantidadeEmEstoque(-1));
        scripts.add((x) -> x.setQuantidadeEmEstoque(0));
        scripts.add((x) -> x.setQuantidadeEmEstoque(1));

        scripts.add((x) -> x.setNome(null));
        scripts.add((x) -> x.setNome(""));
        scripts.add((x) -> x.setNome("  "));
        scripts.add((x) -> x.setNome("  alow "));


        scripts.forEach(script -> {
            try {
                SoutUtils.Divider();
                System.out.println(produto);
                System.out.println("Executando operação");
                script.accept(produto);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            } finally {
                System.out.println("Produto após tentar fazer as alterações");
                System.out.println(produto);
            }
        });

        SoutUtils.Divider();
    }

}
