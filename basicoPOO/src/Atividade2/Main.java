package Atividade2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Classe obj = new Classe();

        System.out.print("Informe o primeiro número: ");
        obj.setNum1(input.nextInt());

        System.out.print("Informe o segundo número: ");
        obj.setNum2(input.nextInt());

        obj.mostrarIntervalo();

        input.close();
    }
}
