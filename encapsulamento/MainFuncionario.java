package encapsulamento;

import java.util.Scanner;

public class MainFuncionario {
    public static void main(String[] args) {
        Scanner oi = new Scanner(System.in);
        Funcionario[] funcionarios = new Funcionario[10];
        int totalFuncionarios = 0;
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Alterar uma informação de um funcionário");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = oi.nextInt();
            oi.nextLine();

            switch (opcao) {
                case 1:
                    if (totalFuncionarios < 10) {
                        System.out.print("Nome: ");
                        String nome = oi.nextLine();
                        System.out.print("Cargo: ");
                        String cargo = oi.nextLine();
                        System.out.print("Salário: R$ ");
                        double salario = oi.nextDouble();

                        funcionarios[totalFuncionarios] = new Funcionario(nome, cargo, salario);
                        totalFuncionarios++;
                        System.out.println("Funcionário cadastrado!");
                    } else {
                        System.out.println("Limite de 10 funcionários atingido!");
                    }
                    break;

                case 2:
                    if (totalFuncionarios == 0) {
                        System.out.println("Nenhum funcionário cadastrado.");
                    } else {
                        System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");
                        for (int i = 0; i < totalFuncionarios; i++) {
                            System.out.print("ID [" + i + "] - ");
                            funcionarios[i].exibir();
                        }
                    }
                    break;

                case 3:
                    if (totalFuncionarios > 0) {
                        System.out.print("Informe o ID do funcionário (0 a " + (totalFuncionarios - 1) + "): ");
                        int id = oi.nextInt();
                        oi.nextLine();

                        if (id >= 0 && id < totalFuncionarios) {
                            System.out.print("Novo Cargo: ");
                            funcionarios[id].setCargo(oi.nextLine());
                            System.out.print("Novo Salário: R$ ");
                            funcionarios[id].setSalario(oi.nextDouble());
                            System.out.println("Dados do funcionário alterados!");
                        } else {
                            System.out.println("ID inválido!");
                        }
                    } else {
                        System.out.println("Nenhum funcionário cadastrado para alterar.");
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