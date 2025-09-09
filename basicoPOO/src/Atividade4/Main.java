package Atividade4;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite quanto você ganha por hora: R$ ");
        double salarioHora = sc.nextDouble();

        System.out.print("Digite o número de horas trabalhadas no mês: ");
        int horasTrabalhadas = sc.nextInt();

        Classe funcionario = new Classe(salarioHora, horasTrabalhadas);

        double salarioBruto = funcionario.calcularSalarioBruto();
        double ir = funcionario.calcularIR();
        double inss = funcionario.calcularINSS();
        double sindicato = funcionario.calcularSindicato();
        double salarioLiquido = funcionario.calcularSalarioLiquido();

        System.out.println("\n+ Salário Bruto : R$ " + String.format("%.2f", salarioBruto));
        System.out.println("- IR (11%) : R$ " + String.format("%.2f", ir));
        System.out.println("- INSS (8%) : R$ " + String.format("%.2f", inss));
        System.out.println("- Sindicato (5%) : R$ " + String.format("%.2f", sindicato));
        System.out.println("= Salário Líquido : R$ " + String.format("%.2f", salarioLiquido));

        sc.close();
    }
}
