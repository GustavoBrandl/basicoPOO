package atividade10;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Classe obj = new Classe();
		
		int desligar = 0;
		do {
			System.out.print("Selecione a opção:" +
					"\n1 - Alterar volume (Atual: " + obj.volumeTv +")" +
					"\n2 - Alterar canal (Atual: " + obj.canalTv + ")" +
					"\n3 - Desligar" + 
					"\nOpção: ");	
			int opcao = input.nextInt();
			
			switch (opcao) {
				case 1:
					System.out.print("Novo volume: ");
					int novoVolume = input.nextInt();
					obj.alterarVolume(novoVolume);
					break;
				case 2:
					System.out.print("Novo cabal: ");
					int novoCanal = input.nextInt();
					obj.alterarCanal(novoCanal);
					break;
				default:
					desligar = 1;
			}
		} while (desligar == 0);
		
		input.close();
	}

}
