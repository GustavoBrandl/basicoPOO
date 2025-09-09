package Atividade1;

public class Classe {

    private String nome = "";
    private String sobrenome = "";

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getNomeCompleto() {
        return "Seu nome completo é: " + nome + " " + sobrenome;
    }
}
