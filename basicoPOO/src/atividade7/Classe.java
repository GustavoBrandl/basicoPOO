package atividade7;

public class Classe {

	String nome = "Pedro";
	int idade = 15;
	double peso = 60;
	int altura = 170;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		this.peso = peso;
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(int altura) {
		this.altura = altura;
	}
	
	public void envelhecer() {
		if (idade <= 21) {
			altura += 0.5;
		}
		idade ++;
	}
	public void engordar(double maisPeso) {
		peso += maisPeso;
	}
	public void emagrecer(double menosPeso) {
		peso += menosPeso;
	}
	public void crescer(int maisAltura) {
		if(maisAltura < 0) {
			
		} else {
			altura += maisAltura;
		}
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Classe [nome=");
		builder.append(nome);
		builder.append(", idade=");
		builder.append(idade);
		builder.append(", peso=");
		builder.append(peso);
		builder.append(", altura=");
		builder.append(altura);
		builder.append("]");
		return builder.toString();
	}
	
	
}
