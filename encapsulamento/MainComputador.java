package encapsulamento;

import java.util.Scanner;

public class MainComputador {
    public static void main(String[] args) {
        Scanner oi = new Scanner(System.in);
        Computador computador = null;
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar computador");
            System.out.println("2 - Exibir computador");
            System.out.println("3 - Alterar uma informação");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = oi.nextInt();
            oi.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Marca: ");
                    String marca = oi.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = oi.nextLine();
                    System.out.print("Defeito relatado: ");
                    String defeito = oi.nextLine();
                    computador = new Computador(marca, modelo, defeito);
                    System.out.println("Computador registrado!");
                    break;

                case 2:
                    if (computador != null) {
                        computador.exibirDados();
                    } else {
                        System.out.println("Nenhum computador cadastrado.");
                    }
                    break;

                case 3:
                    if (computador != null) {
                        System.out.print("Digite o novo relato do defeito: ");
                        computador.setDefeito(oi.nextLine());
                        System.out.println("Defeito atualizado!");
                    } else {
                        System.out.println("Nenhum computador cadastrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}