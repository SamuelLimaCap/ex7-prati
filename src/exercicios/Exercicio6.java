package exercicios;

import exercicios.models.exSix.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Exercicio6 implements Exercicio {
    @Override
    public void executar() {

        System.out.println("Executando exercicio 6");
        var p1 = new Produto("celular", new Dinheiro(BigDecimal.valueOf(1200), Moeda.Real));
        var p2 = new Produto("pc das casas bahia", new Dinheiro(BigDecimal.valueOf(2200), Moeda.Real));

        var ic1 = new ItemCarrinho(p1, 1);
        var ic2 = new ItemCarrinho(p2, 2);

        var c1 = new Carrinho(List.of(ic1, ic2));
        var c2 = new Carrinho(List.of());

        var cupom1 = new Cupom(BigDecimal.valueOf(0.3));
        var cupom2 = new Cupom(BigDecimal.valueOf(0.4));

        List<Consumer<Carrinho>> scripts = new ArrayList<>();

        scripts.add(carrinho -> carrinho.removeItem(ic1));
        scripts.add(carrinho -> carrinho.addItem(ic1));
        scripts.add(carrinho -> carrinho.addItem(ic1));
        scripts.add(carrinho -> carrinho.addItem(ic2));

        scripts.add(carrinho -> carrinho.aplicarCupom(cupom1));
        scripts.add(carrinho -> carrinho.aplicarCupom(cupom1));
        scripts.add(carrinho -> carrinho.aplicarCupom(cupom2));

        scripts.forEach(script -> {
                try {
                    script.accept(c1);
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
        });
        SoutUtils.Divider();
        scripts.forEach(script -> {
            try {
                script.accept(c2);
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        });
        SoutUtils.Divider();
    }
}
