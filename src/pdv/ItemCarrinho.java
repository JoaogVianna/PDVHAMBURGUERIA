package pdv;

public class ItemCarrinho {

    Produto produto;
    int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    double getSubtotal() {
        return produto.preco * quantidade;
    }
}
