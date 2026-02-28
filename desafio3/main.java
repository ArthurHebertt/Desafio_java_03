package desafio3;


public class main {
    static void main(String[] args) {
        Ninja Naruto = new Ninja();
        Naruto.nome = "Naruto Uzumaki";
        Naruto.idade = 17;
        Naruto.missao = "Escoltar Viajante";
        Naruto.nivelDeDificuldade = "C";
        Naruto.statusDaMissao = "Em andamento";
        Naruto.mostrarInformacoes();


        Uchiha Sasuke = new Uchiha ();
        Sasuke.nome = "Sasuke Uchiha";
        Sasuke.idade = 17;
        Sasuke.nivelDeDificuldade = "B";
        Sasuke.missao = "Reconhecimento de base inimiga";
        Sasuke.statusDaMissao = "Em andamento";
        Sasuke.mostrarHabilidadeEspecial();
        Sasuke.mostrarInformacoes();

    }
}
