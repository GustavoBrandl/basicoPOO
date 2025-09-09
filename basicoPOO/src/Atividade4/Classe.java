package Atividade4;

public class Classe {
    private double salarioHora;
    private int horasTrabalhadas;

    public Classe(double salarioHora, int horasTrabalhadas) {
        this.salarioHora = salarioHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double calcularSalarioBruto() {
        return salarioHora * horasTrabalhadas;
    }

    public double calcularIR() {
        return calcularSalarioBruto() * 0.11;
    }

    public double calcularINSS() {
        return calcularSalarioBruto() * 0.08;
    }

    public double calcularSindicato() {
        return calcularSalarioBruto() * 0.05;
    }

    public double calcularDescontos() {
        return calcularIR() + calcularINSS() + calcularSindicato();
    }

    public double calcularSalarioLiquido() {
        return calcularSalarioBruto() - calcularDescontos();
    }
}
