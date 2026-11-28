package excecoes;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Exemplo interativo (execute este arquivo com Shift+F6 no NetBeans).
 * Repete a leitura até o usuário digitar um inteiro válido.
 */
public class EntradaSegura {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade = lerInteiro(sc, "Digite sua idade: ");
        System.out.println("Idade lida: " + idade);

        ContaBancaria conta = new ContaBancaria("Você", 100);
        boolean concluido = false;
        while (!concluido) {
            double valor = lerInteiro(sc, "Valor do saque (saldo R$ 100): ");
            try {
                conta.sacar(valor);
                concluido = true;
            } catch (SaldoInsuficienteException e) {
                System.out.println(e.getMessage() + ". Tente outro valor.");
            } catch (ValorInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.printf("Saldo restante: R$ %.2f%n", conta.getSaldo());
    }

    static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Isso não é um número inteiro.");
                sc.nextLine();   // descarta a entrada inválida; sem isso, o laço seria infinito
            }
        }
    }
}
