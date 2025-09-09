package atividade8;

public class Classe {
    private int numeroConta;
    private String nome;
    private double saldo;

    public Classe(int numeroConta, String nome, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.nome = nome;
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("Saldo inicial inválido, definido como 0.");
        }
    }

    public void alterarNome(String novoNome) {
        if (novoNome != null && !novoNome.isEmpty()) {
            this.nome = novoNome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public void deposito(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }

    public void saque(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        } else {
            System.out.println("Saque inválido! Verifique o valor e saldo disponível.");
        }
    }

    public void exibirConta() {
        System.out.println("\n=== Dados da Conta ===");
        System.out.println("Conta: " + numeroConta);
        System.out.println("Nome: " + nome);
        System.out.println("Saldo: R$ " + saldo);
    }
}
