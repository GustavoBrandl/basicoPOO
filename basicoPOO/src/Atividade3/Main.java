package Atividade3;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Classe obj = new Classe();
		
		System.out.print("Informe um numero: ");
		obj.setNum1(input.nextInt());
		System.out.print("Informe um numero: ");
		obj.setNum2(input.nextInt());
		
		System.out.print("Soma: " + obj.somar());
		System.out.print("Diferença: " + obj.subtrair());
		System.out.print("Produto: " + obj.multiplicar());
		System.out.print("Razão: " + obj.dividir());
		input.close();
	}

}
