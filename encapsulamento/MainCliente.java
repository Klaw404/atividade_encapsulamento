package encapsulamento;

import java.util.Scanner;

public class MainCliente {
    public static void main(String[] args) {
        Scanner oi = new Scanner(System.in);
        Cliente cliente = null;
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Exibir cliente");
            System.out.println("3 - Alterar uma informação do cliente");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = oi.nextInt();
            oi.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome: ");
                    String nome = oi.nextLine();
                    System.out.print("Digite o CPF: ");
                    String cpf = oi.nextLine();
                    System.out.print("Digite o e-mail: ");
                    String email = oi.nextLine();
                    cliente = new Cliente(nome, cpf, email);
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:
                    if (cliente != null) {
                        cliente.exibirDados();
                    } else {
                        System.out.println("Nenhum cliente cadastrado.");
                    }
                    break;

                case 3:
                    if (cliente != null) {
                        System.out.println("O que deseja alterar?");
                        System.out.println("1 - Nome | 2 - CPF | 3 - E-mail");
                        int alt = oi.nextInt();
                        oi.nextLine();
                        if (alt == 1) {
                            System.out.print("Novo nome: ");
                            cliente.setNome(oi.nextLine());
                        } else if (alt == 2) {
                            System.out.print("Novo CPF: ");
                            cliente.setCpf(oi.nextLine());
                        } else if (alt == 3) {
                            System.out.print("Novo E-mail: ");
                            cliente.setEmail(oi.nextLine());
                        }
                        System.out.println("Informação atualizada!");
                    } else {
                        System.out.println("Nenhum cliente cadastrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}