package desafio3;

import java.util.Scanner;

public class MainDificil {  static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    Scanner entrada = new Scanner(System.in);

    int tamanhoDaLista = 5;
    Ninja [] listaDeNinjas = new Ninja[tamanhoDaLista];
    listaDeNinjas [0] = new Ninja();
    listaDeNinjas [1] = new Ninja();
    listaDeNinjas [2] = new Ninja();
    listaDeNinjas [3] = new Ninja();
    listaDeNinjas [4] = new Ninja();

    int numeroDeNinjasCadastrados = 0;

    int opcao = 0;
    String entrada1 = "";

    while (opcao !=4) {

        System.out.println("===== Menu Ninja =====");
        System.out.println("1. Mostrar lista de Ninjas");
        System.out.println("2. Adicionar Novos Ninjas a lista");
        System.out.println("3. Atualizar informações sobre algum Ninja");
        System.out.println("4. Sair");
        System.out.print("Escolha uma opção: ");
        System.out.println();
        opcao = scanner.nextInt();

        switch (opcao) {

            // Lista de Ninjas
            case 1: if (numeroDeNinjasCadastrados == 0) {
                System.out.println(" Não há Ninjas Cadastrados");
            } else {
                for (int i = 0; i < numeroDeNinjasCadastrados; i++) {
                    System.out.println("Lista de Ninjas : ");
                    listaDeNinjas[i].mostrarInformacoes();

                }
            } break;

            // Adicionar Ninjas
            case 2: if (numeroDeNinjasCadastrados >= tamanhoDaLista) {
                System.out.println("A lista já esta cheia");
            } else {
                Ninja novoNinja = new Ninja ();
                System.out.println("Preencha os dados do Novo Ninja");
                System.out.println("Nome: ");
                novoNinja.nome = entrada.nextLine();
                System.out.println("__________________________");
                System.out.println("Idade:");
                novoNinja.idade = scanner.nextInt();
                System.out.println("__________________________");
                System.out.println("Missão:");
                novoNinja.missao = entrada.nextLine();
                System.out.println("__________________________");
                System.out.println("Nivel da Missão:");
                novoNinja.nivelDeDificuldade = entrada.nextLine();
                System.out.println("__________________________");
                ;System.out.println("Status da Missão:");
                novoNinja.statusDaMissao = entrada.nextLine();

                listaDeNinjas[numeroDeNinjasCadastrados] = novoNinja;
                numeroDeNinjasCadastrados ++;

            } break;



            case 3:
                if (numeroDeNinjasCadastrados == 0 ) {
                    System.out.println("Não há Ninjas cadastrados");
                }  else {
                    System.out.println("Digite o indice do Ninja a atualizar");
                    int indice = scanner.nextInt();

                    if (indice == 0 ) {
                        System.out.println("Ninja não foi encontrado");
                    } else {
                        System.out.println("Atualizando as informações de: " + listaDeNinjas[indice].nome);
                        System.out.println("Atualizar nome: ");
                        listaDeNinjas[indice].nome = entrada.nextLine();

                        System.out.println("Atualizar idade: ");
                        listaDeNinjas[indice].idade = scanner.nextInt();

                        System.out.println("Atualizar missão: ");
                        listaDeNinjas[indice].missao = entrada.nextLine();

                        System.out.println("Atualizar nivel da missão: ");
                        listaDeNinjas[indice].nivelDeDificuldade= entrada.nextLine();

                        System.out.println("Atualizar status da missão: ");
                        listaDeNinjas[indice].statusDaMissao = scanner.nextLine();

                        System.out.println("Ninja atualizado com sucesso!");
                    }
                } break;

            case 4:
                System.out.println("fechando o programa");
                break;

            default:
                System.out.println("Escolha uma opção válida");
                break;

        }
    } scanner.close();
}
}
