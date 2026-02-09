package pdv;

import java.util.ArrayList;

public class Carrinho {

    ArrayList<ItemCarrinho> itens = new ArrayList<>();

    void adicionarProduto(Produto produto) {

        // se o produto já existe, só aumenta a quantidade
        for (ItemCarrinho item : itens) {
            if (item.produto == produto) {
                item.quantidade++;
                System.out.println(produto.nome + " +1");
                return;
            }
        }

        // se não existe, cria novo item
        itens.add(new ItemCarrinho(produto, 1));
        System.out.println(produto.nome + " adicionado.");
    }

    double calcularTotal() {
        double total = 0;
        for (ItemCarrinho item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    void mostrarCarrinho() {
        System.out.println("\n--- CARRINHO ---");
        for (ItemCarrinho item : itens) {
            System.out.println(
                    item.quantidade + "x " +
                            item.produto.nome +
                            " = R$ " + item.getSubtotal()
            );
        }
    }
}
