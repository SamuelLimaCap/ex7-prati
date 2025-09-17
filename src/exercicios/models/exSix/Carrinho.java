package exercicios.models.exSix;

import java.util.ArrayList;
import java.util.List;

public record Carrinho(List<ItemCarrinho> itens, boolean cupomAplicado) {
    public Carrinho(List<ItemCarrinho> itens) {
        this(itens, false);
    }

    public Carrinho addItem(ItemCarrinho item) {
        if (itens.contains(item)) {
            throw new RuntimeException("Esse item ja foi adicionado ao carrinho");
        }

        var newItems = itens();
        newItems.add(item);
        System.out.println("Item adicionado ao carrinho");
        return new Carrinho(newItems);
    }

    public Carrinho removeItem(ItemCarrinho item) {
        var newItems = new ArrayList<ItemCarrinho>(itens);
        if (newItems.contains(item)) {
            newItems.remove(item);
            return new Carrinho(newItems);
        }
        throw new RuntimeException("Esse item não existe no carrinho");
    }

    public Carrinho aplicarCupom(Cupom cupom) {
        if (cupomAplicado) {
            throw new RuntimeException("Cupom já aplicado a esta compra");
        }

        if (cupom != null && cupom.desconto().floatValue() > 0.3) {
            throw new RuntimeException("Desconto não pode ser maior que 30%");
        }

        var newItems = itens().stream().map((itemCarrinho -> {
            return new ItemCarrinho(new Produto(itemCarrinho.produto().nome(), new Dinheiro(itemCarrinho.produto().preço().valor().multiply(cupom.desconto()), itemCarrinho.produto().preço().moeda())), itemCarrinho.quantidade());
        })).toList();

        System.out.println("Cupom aplicado ao carrinho");

        return new Carrinho(newItems, true);
    }
}
