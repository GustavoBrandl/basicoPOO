package Atividade1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Classe obj = new Classe();

        System.out.print("Informe seu nome: ");
        obj.setNome(input.nextLine());

        System.out.print("Informe seu sobrenome: ");
        obj.setSobrenome(input.nextLine());

        System.out.println(obj.getNomeCompleto());

        input.close();
    }
}
