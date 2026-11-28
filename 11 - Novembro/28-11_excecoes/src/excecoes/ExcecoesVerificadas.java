package excecoes;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Exceções verificadas (checked): subclasses de Exception que não herdam de
 * RuntimeException. O compilador obriga a escolher uma de duas opções:
 *   1) tratar com try/catch;
 *   2) declarar com throws e repassar a responsabilidade a quem chamou.
 *
 * Experimente apagar o try/catch de lerPrimeiraLinha: o código deixa de compilar.
 */
public class ExcecoesVerificadas {

    public static void executar() {
        // Opção 1: quem chama trata.
        try {
            String linha = lerPrimeiraLinha("arquivo-que-nao-existe.txt");
            System.out.println("Primeira linha: " + linha);
        } catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            // A ordem importa: a subclasse (FileNotFoundException) vem antes da superclasse.
            System.out.println("IOException: " + e.getMessage());
        }

        // Thread.sleep declara InterruptedException, que também é verificada.
        try {
            System.out.println("Esperando meio segundo...");
            Thread.sleep(500);
            System.out.println("Pronto");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Opção 2: o método declara "throws" e não trata.
     * try-with-resources fecha o arquivo automaticamente, mesmo se houver erro.
     */
    static String lerPrimeiraLinha(String caminho) throws IOException {
        try (BufferedReader leitor = new BufferedReader(new FileReader(caminho))) {
            return leitor.readLine();
        }
    }
}
