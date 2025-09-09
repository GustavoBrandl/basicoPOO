package Atividade6;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Classe obj = new Classe();

		int sair = 0;
		do {
			System.out.print("1 - Mudar valor do lado; \n2 - Retornar valor do lado; \n3 - Calcular areas; \n0 - Sair");
			int opcao = input.nextInt();
			
			switch (opcao) {
				case 1:
					System.out.print("Informe o novo valor: ");
					obj.setLado(input.nextInt());
					break;
				case 2:
					System.out.print(obj.getLado());
					break;
				case 3: 
					System.out.print("Area: " + obj.area());
			}
		} while (sair == 0);
		
		input.close();
	}

}
