package pdv;

import java.util.Scanner;

public class PDV {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Produto p1 = new Produto("Smash Bacon", 32.90);
        Produto p2 = new Produto("Cheddar Duplo", 35.50);
        Produto p3 = new Produto("Batata Frita", 14.00);

        Carrinho carrinho = new Carrinho();
        int opcao;

        do {
            System.out.println("\n1 - Smash");
            System.out.println("2 - Cheddar");
            System.out.println("3 - Batata Frita");
            System.out.println("0 - Finalizar");

            opcao = sc.nextInt();

            if (opcao == 1) carrinho.adicionarProduto(p1);
            else if (opcao == 2) carrinho.adicionarProduto(p2);
            else if (opcao == 3) carrinho.adicionarProduto(p3);

            carrinho.mostrarCarrinho();

        } while (opcao != 0);

        System.out.println("\nTotal a pagar: R$ " + carrinho.calcularTotal());
        sc.close();
    }
}
