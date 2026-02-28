package desafio3;

public class Uchiha extends Ninja{ String habilidadeEspecial;

    public String mostrarHabilidadeEspecial () {
        return "Habilidade Ocular - Sharingan";
    }


    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Habilidade Especial : " + mostrarHabilidadeEspecial());
    }
}
