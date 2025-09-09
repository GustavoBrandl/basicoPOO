package atividade11;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Classe obj = new Classe();

		System.out.print("Selecione o tipo de combustivel: " + 
				"\n1 - Gasolina" +
				"\n2 - Diesel" + 
				"\n3 - Alcool" +
				"\nOpção: ");
		int opcao = input.nextInt();
		
		switch (opcao) {
			case 1:
				obj.setTipoCombustivel("Gasolina");
				obj.setValorLitro(6.17);
				break;
			case 2:
				obj.setTipoCombustivel("Diesel");
				obj.setValorLitro(6.10);
				break;
			case 3:
				obj.setTipoCombustivel("Alcoool");
				obj.setValorLitro(4.13);
				break;
		}
		
		System.out.print("\nQuantidade de " + obj.tipoCombustivel + " armazenado: ");
		double quantidade = input.nextDouble();
		obj.setQuantidadeCombustivel(quantidade);
		
		int sair = 0;
		do {
			System.out.print("\nSelecione a função:" + 
					"\n1 - Abastecer por valor" +
					"\n2 - Abastecer po litro" + 
					"\n3 - Alterar total de combustivel" + 
					"\n4 - Sair" +
					"\nOpção: ");
			opcao = input.nextInt();
			
			switch (opcao) {
				case 1:
					System.out.print("\nValor a abastecer: ");
					double valorAbastecido = input.nextDouble();
					System.out.printf("Quantidade litros abastecidos: %.2f%n", obj.abastecerPorValor(valorAbastecido));
					System.out.printf("Gasolina armazenada total: %.2f%n", obj.quantidadeCombustivel);
					break;
				case 2: 
					System.out.print("\nLitros a abastecer: ");
					double litrosAbastecidos = input.nextDouble();
					System.out.printf("Valor a pagar: %.2f%n", obj.abastecerPorLitro(litrosAbastecidos));
					System.out.printf("Gasolina armazenada total: %.2f%n", obj.quantidadeCombustivel);
					break;
				case 3:
					System.out.println("\nQual a nova quantidade de litros abastecidos: ");
					quantidade = input.nextDouble();
					break;
				case 4:
					sair = 1;
				default:
					sair = 1;
			}
		} while (sair == 0);
		
		input.close();
	}

}
