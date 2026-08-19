package br.com.techcorp.main;

import br.com.techcorp.model.ControleDeAcesso;
import br.com.techcorp.model.Funcionario;

public class MainTechCorp {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("T-001","Alice","Desenvolvedora");
        Funcionario f2 = new Funcionario("T-001","Alice Still Life","Desenvolvedora");

        ControleDeAcesso controle = new ControleDeAcesso();

        System.out.println("--- 1. Teste da Catraca (ArrayList) ---");
        controle.registrarPassagem(f1);
        controle.registrarPassagem(f2);
        System.out.println("Total de passagens na catraca: " + controle.getHistoricoCatraca().size());

        System.out.println("\n--- 2. Teste da Sala Segura (HashSet) ---");
        controle.concederAcessoSala(f1);
        controle.concederAcessoSala(f2);
    }
}