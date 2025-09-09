package atividade10;

public class Classe {
	
	int volumeTv = 10;
	int canalTv = 1;
	public int getVolumeTv() {
		return volumeTv;
	}
	public void setVolumeTv(int volumeTv) {
		this.volumeTv = volumeTv;
	}
	public int getCanalTv() {
		return canalTv;
	}
	public void setCanalTv(int canalTv) {
		this.canalTv = canalTv;
	}
	
	public void alterarVolume (int novoVolume) {
		if (novoVolume >= 0 && novoVolume <=100) {
			volumeTv = novoVolume;
		}
	}
	
	public void alterarCanal (int novoCanal) {
		if (novoCanal > 0) {
			canalTv = novoCanal;
		}
	}
}
