package exercicios.models.exSeven;

import exercicios.models.Produto;

import java.util.Objects;

public class ProdutoEntity extends Entity{
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public ProdutoEntity(String nome, double preco, int quantidadeEmEstoque) {
        super(null);
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null) throw new IllegalArgumentException("Nome não pode ser vazio");
        var nomeValidacao = nome.trim();
        if (nomeValidacao.isBlank()) throw new IllegalArgumentException("Nome não pode ser vazio");
        this.nome = nomeValidacao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço nao pode ser negativo");
        this.preco = preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) throw new IllegalArgumentException("Quantidade não pode ser negativo");
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidadeEmEstoque=" + quantidadeEmEstoque +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ProdutoEntity that)) return false;
        return Double.compare(preco, that.preco) == 0 && quantidadeEmEstoque == that.quantidadeEmEstoque && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, preco, quantidadeEmEstoque);
    }
}
