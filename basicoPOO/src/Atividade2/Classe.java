package Atividade2;

public class Classe {

    private int num1 = 0;
    private int num2 = 0;

    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public void mostrarIntervalo() {
        int inicio = num1;
        int fim = num2;

        if (inicio > fim) {
            System.out.println("Os valores foram informados em ordem inversa. "
                             + "O programa irá inverter os limites.");
            int temp = inicio;
            inicio = fim;
            fim = temp;
        }

        System.out.println("Números no intervalo de " + inicio + " até " + fim + ":");
        for (int i = inicio; i <= fim; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
