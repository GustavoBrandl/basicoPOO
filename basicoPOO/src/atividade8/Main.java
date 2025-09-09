package atividade8;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número da conta: ");
        int numeroConta = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite o nome do titular: ");
        String nome = sc.nextLine();

        System.out.print("Digite o saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        Classe conta = new Classe(numeroConta, nome, saldoInicial);

        int opcao;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Exibir conta");
            System.out.println("2 - Alterar nome");
            System.out.println("3 - Depósito");
            System.out.println("4 - Saque");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    conta.exibirConta();
                    break;
                case 2:
                    System.out.print("Digite o novo nome: ");
                    String novoNome = sc.nextLine();
                    conta.alterarNome(novoNome);
                    break;
                case 3:
                    System.out.print("Digite o valor do depósito: ");
                    double valorDep = sc.nextDouble();
                    conta.deposito(valorDep);
                    break;
                case 4:
                    System.out.print("Digite o valor do saque: ");
                    double valorSaq = sc.nextDouble();
                    conta.saque(valorSaq);
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
