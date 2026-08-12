package encapsulamento;

import java.util.Scanner;

public class MainProduto {
    public static void main(String[] args) {
        Scanner oi = new Scanner(System.in);
        Produto[] produtos = new Produto[10];
        int totalProdutos = 0;
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Alterar uma informação de um produto");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = oi.nextInt();
            oi.nextLine();

            switch (opcao) {
                case 1:
                    if (totalProdutos < 10) {
                        System.out.print("Nome do produto: ");
                        String nome = oi.nextLine();
                        System.out.print("Preço: R$ ");
                        double preco = oi.nextDouble();
                        System.out.print("Quantidade: ");
                        int qtd = oi.nextInt();

                        produtos[totalProdutos] = new Produto(nome, preco, qtd);
                        totalProdutos++;
                        System.out.println("Produto cadastrado na posição " + totalProdutos + "!");
                    } else {
                        System.out.println("Limite de 10 produtos atingido!");
                    }
                    break;

                case 2:
                    if (totalProdutos == 0) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        System.out.println("\n--- LISTA DE PRODUTOS ---");
                        for (int i = 0; i < totalProdutos; i++) {
                            System.out.print("ID [" + i + "] - ");
                            produtos[i].exibir();
                        }
                    }
                    break;

                case 3:
                    if (totalProdutos > 0) {
                        System.out.print("Informe o ID do produto para alterar (0 a " + (totalProdutos - 1) + "): ");
                        int id = oi.nextInt();
                        if (id >= 0 && id < totalProdutos) {
                            System.out.print("Novo preço: R$ ");
                            produtos[id].setPreco(oi.nextDouble());
                            System.out.println("Preço atualizado com sucesso!");
                        } else {
                            System.out.println("ID inválido!");
                        }
                    } else {
                        System.out.println("Nenhum produto para alterar.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}