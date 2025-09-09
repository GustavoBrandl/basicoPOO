package atividade7;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Classe obj = new Classe();
		
		System.out.print("Informe seu nome: ");
		obj.setNome(input.nextLine());
		
		System.out.print("Informe sua idade: ");
		obj.setIdade(input.nextInt());
		
		System.out.print("Informe seu peso: ");
		obj.setPeso(input.nextDouble());
		
		System.out.print("Informe sua altura (em CM): ");
		obj.setAltura(input.nextInt());
		
		int morrer = 0;
	
		do {
			System.out.print("\n=== MENU ===" + 
					"\n1 - Envelhecer" + 
					"\n2 - Engordar" + 
					"\n3 - Emagrecer" + 
					"\n4 - Crescer" +
					"\n5 - Exibir perfil" + 
					"\n0 - Fechar" +
					"Opção: ");
			int opcao = input.nextInt();
			
			switch (opcao) {
				case 1:
					System.out.println("\n=== Envelhecer ===");
					obj.envelhecer();
					System.out.print(obj);
					break;
				case 2:
					System.out.println("\n=== Engordar ===");
					System.out.print("Qual o peso ganho: ");
					double maisPeso = input.nextDouble();
					obj.engordar(maisPeso);
					System.out.print(obj);
					break;
				case 3:
					System.out.println("\n=== Emagrecer ===");
					System.out.print("Qual o peso perdido: ");
					double menosPeso = input.nextDouble();
					obj.emagrecer(menosPeso);
					System.out.print(obj);
					break;
				case 4:
					System.out.println("\n=== Crescer ===");
					System.out.print("Qual a altura ganha: ");
					double maisAltura = input.nextDouble();
					obj.emagrecer(maisAltura);
					System.out.print(obj);
					break;
				case 5:
					System.out.println("\n=== Perfil ===");
					System.out.print(obj);
					break;
				default: 
					morrer = 1;
					break;
			}
			
		} while (morrer == 0);

		input.close();
	}
}
