package Atividade5;

public class Classe {

	double cachorroQuente = 1.20;
	double bauruSimples = 1.30;
	double bauruOvo = 1.50;
	double hamburguer = 1.20;
	double chesseburguer = 1.30;
	double refrigerante = 1;
	double total = 0;
	
	public double getCachorroQuente() {
		return cachorroQuente;
	}
	public void setCachorroQuente(double cachorroQuente) {
		this.cachorroQuente = cachorroQuente;
	}
	public double getBauruSimples() {
		return bauruSimples;
	}
	public void setBauruSimples(double bauruSimples) {
		this.bauruSimples = bauruSimples;
	}
	public double getBauruOvo() {
		return bauruOvo;
	}
	public void setBauruOvo(double bauruOvo) {
		this.bauruOvo = bauruOvo;
	}
	public double getHamburguer() {
		return hamburguer;
	}
	public void setHamburguer(double hamburguer) {
		this.hamburguer = hamburguer;
	}
	public double getChesseburguer() {
		return chesseburguer;
	}
	public void setChesseburguer(double chesseburguer) {
		this.chesseburguer = chesseburguer;
	}
	public double getRefrigerante() {
		return refrigerante;
	}
	public void setRefrigerante(double refrigerante) {
		this.refrigerante = refrigerante;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	
	
	public void somarPreco (double preco, int quantidade) {
		total += (preco * quantidade);
	}
	
}
