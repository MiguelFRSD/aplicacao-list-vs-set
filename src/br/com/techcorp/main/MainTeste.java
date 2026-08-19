package br.com.techcorp.main;

import br.com.techcorp.model.ControleDeAcesso;
import br.com.techcorp.model.Funcionario;

public class MainTeste {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("123","jao","zelador");
        Funcionario f2 = new Funcionario("456","loes","repositor");

        ControleDeAcesso controle = new ControleDeAcesso();

        controle.registrarPassagem(f1);
        controle.registrarPassagem(f2);
        controle.concederAcessoSala(f1);
        controle.concederAcessoSala(f1);

        System.out.println("Os funcionários são iguais? " + f1.equals(f2));
        System.out.println(f1);
        System.out.println("Total de passagens na catraca " + controle.getHistoricoCatraca().size());
    }
}