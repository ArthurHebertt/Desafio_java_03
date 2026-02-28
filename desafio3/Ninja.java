package desafio3;

public class Ninja {  String nome;
    int idade;
    String missao;
    String nivelDeDificuldade;
    String statusDaMissao;

    public void mostrarInformacoes(){
        System.out.println("Nome do Ninja : " +nome);
        System.out.println("Idade: " +idade);
        System.out.println("Sua Missão : " +missao);
        System.out.println("Nivel : " +nivelDeDificuldade);
        System.out.println("Status Atual da Missão : " +statusDaMissao);
    }
}
