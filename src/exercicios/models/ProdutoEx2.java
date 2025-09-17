package exercicios.models;

public class ProdutoEx2 extends Produto {

    public ProdutoEx2(String nome, double preco, int quantidadeEmEstoque) {
        super(nome, preco, quantidadeEmEstoque);
    }

    public void aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50) throw new IllegalArgumentException("Porcentagem precisa ser entre 0 e 50");

        super.setPreco((getPreco() * porcentagem / 100));
    }



}
