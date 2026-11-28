package excecoes;

/**
 * Roteiro da monitoria sobre exceções.
 *
 * Cada parte pode ser executada sozinha: comente as chamadas que não
 * forem apresentadas. A entrada de dados com Scanner fica em
 * EntradaSegura, que tem o próprio main.
 */
public class Main {

    public static void main(String[] args) {
        titulo("1. Exceções comuns (não verificadas, unchecked)");
        ExcecoesComuns.executar();

        titulo("2. Exceções verificadas (checked)");
        ExcecoesVerificadas.executar();

        titulo("3. Exceções personalizadas");
        ExcecoesPersonalizadas.executar();

        titulo("4. Propagação e encadeamento");
        Propagacao.executar();

        titulo("Fim: o programa chegou até aqui sem quebrar");
    }

    static void titulo(String texto) {
        System.out.println();
        System.out.println("==== " + texto + " ====");
    }
}
