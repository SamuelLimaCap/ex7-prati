package exercicios.models.exSix;

public record ItemCarrinho(Produto produto, int quantidade) {
    public ItemCarrinho(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade não pode ser menor ou igual a 0");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }
}
