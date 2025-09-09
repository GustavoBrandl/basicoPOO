package atividade11;

public class Classe {
	
		String tipoCombustivel = "Gasolina";
		double valorLitro = 6.17;
		double quantidadeCombustivel = 100;
		
		public String getTipoCombustivel() {
			return tipoCombustivel;
		}
		public void setTipoCombustivel(String tipoCombustivel) {
			this.tipoCombustivel = tipoCombustivel;
		}
		public double getValorLitro() {
			return valorLitro;
		}
		public void setValorLitro(double valorLitro) {
			this.valorLitro = valorLitro;
		}
		public double getQuantidadeCombustivel() {
			return quantidadeCombustivel;
		}
		public void setQuantidadeCombustivel(double quantidadeCombustivel) {
			this.quantidadeCombustivel = quantidadeCombustivel;
		}
		
		public double abastecerPorValor(double valorAbastecido){
			if (valorAbastecido < 0) {
				return 0;
			}
			quantidadeCombustivel -= (valorAbastecido / valorLitro);
			alterarQuantidadeCombustivel (quantidadeCombustivel);
			return valorAbastecido / valorLitro;
		}
		public double abastecerPorLitro(double litroAbastecido) {
			if (litroAbastecido < 0) {
				return 0;
			}
			quantidadeCombustivel -= litroAbastecido;
			alterarQuantidadeCombustivel (quantidadeCombustivel);
			return litroAbastecido * valorLitro;
		}
		public void alterarQuantidadeCombustivel (double quantidadeCombustivel) {
			if (quantidadeCombustivel < 0) {
			} else {
				this.quantidadeCombustivel = quantidadeCombustivel;
			}
		}
		
}
