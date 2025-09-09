package Atividade5;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		Classe obj = new Classe();
		
		int quantidade = 0;
		int sair = 0;
		do {
			System.out.print("=== MENU ===" + 
					"\n100 - Cachorro Quente - R$ 1,20" + 
					"\n101 - Bauru Simples - R$ 1,30" + 
					"\n102 - Bauru com Ovo -  R$ 1,50" + 
					"\n103 - Hamburguer - R$ 1,20" + 
					"\n104 - Cheeseburguer - R$ 1,30" +
					"\n105 - Refrigerante - R$ 1,00" +
					"\n000 - Sair" +
					"\nOpção: ");
			int opcao = input.nextInt();
			
			switch (opcao) {
				case 100:
					System.out.print("Quantidade: ");
					quantidade = input.nextInt();
					obj.somarPreco(obj.getCachorroQuente(), quantidade);
					break;
				case 101:
					System.out.print("Quantidade: ");
					quantidade = input.nextInt();
					obj.somarPreco(obj.getBauruSimples(), quantidade);
					break;
				case 102:
					System.out.print("Quantidade: ");
					quantidade = input.nextInt();
					obj.somarPreco(obj.getBauruOvo(), quantidade);
					break;
				case 103:
					System.out.print("Quantidade: ");
					quantidade = input.nextInt();
					obj.somarPreco(obj.getHamburguer(), quantidade);
					break;
				case 104:
					System.out.print("Quantidade: ");
					quantidade = input.nextInt();
					obj.somarPreco(obj.getChesseburguer(), quantidade);
					break;
				case 105:
					System.out.print("Quantidade: ");
					quantidade = input.nextInt();
					obj.somarPreco(obj.getRefrigerante(), quantidade);
					break;
				default:
					sair = 1;
				break;
			}
		} while (sair == 0);
		
		System.out.print("Pagar " + obj.total);
		
		input.close();
	}

}
