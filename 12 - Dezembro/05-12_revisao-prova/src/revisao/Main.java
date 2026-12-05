package revisao;

import revisao.estacionamento.Q05;
import revisao.estacionamento.Q08;
import revisao.q02.Q02;
import revisao.q04.Q04;
import revisao.q06.Q06;


public class Main {

    public static void main(String[] args) {
        titulo("Questão 2: polimorfismo");
        Q02.main(args);
        titulo("Questão 4: versão corrigida");
        Q04.main(args);
        titulo("Questão 5: estacionamento");
        Q05.main(args);
        titulo("Questão 6: try/catch/finally");
        Q06.main(args);
        titulo("Questão 8: exceções no estacionamento");
        Q08.main(args);
    }

    static void titulo(String texto) {
        System.out.println();
        System.out.println("==== " + texto + " ====");
    }
}
