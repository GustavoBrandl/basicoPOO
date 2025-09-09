package Atividade3;

public class Classe {

	int num1 = 1;
	int num2 = 1;
	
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
	
	public int somar() {
		return num1+num2;
	}
	
	public int subtrair() {
		return num1-num2;
	}
	
	public int multiplicar() {
		return num1*num2;
	}
	
	public int dividir() {
		return num1/num2;
	}
}
