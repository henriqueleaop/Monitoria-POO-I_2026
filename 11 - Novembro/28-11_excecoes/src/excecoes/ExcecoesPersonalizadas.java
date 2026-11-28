package excecoes;

/**
 * Uso das exceções personalizadas da ContaBancaria.
 */
public class ExcecoesPersonalizadas {

    public static void executar() {
        ContaBancaria conta = new ContaBancaria("Ana", 100);
        System.out.printf("Conta de %s com R$ %.2f%n", conta.getTitular(), conta.getSaldo());

        // Verificada: sem este try/catch, a linha conta.sacar(...) não compila.
        try {
            conta.sacar(30);
            System.out.printf("Saque de R$ %.2f ok. Saldo: R$ %.2f%n", 30.0, conta.getSaldo());
            conta.sacar(500);
            System.out.println("Nunca imprime");
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
            System.out.printf("Faltam R$ %.2f%n", e.getFalta());   // dado extra da exceção
        }

        // Não verificada: compila sem try/catch, mas, se acontecer, encerra o programa.
        try {
            conta.depositar(-50);
        } catch (ValorInvalidoException e) {
            System.out.println("ValorInvalidoException: " + e.getMessage());
        }

        // Exceção padrão da biblioteca, usada para validar argumentos.
        try {
            new ContaBancaria("", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        // Polimorfismo nos catch: RuntimeException captura ValorInvalidoException
        // e IllegalArgumentException, porque ambas são suas subclasses.
        try {
            conta.depositar(-1);
        } catch (RuntimeException e) {
            System.out.println("Capturada como RuntimeException: "
                    + e.getClass().getSimpleName());
        }

        System.out.printf("Saldo final: R$ %.2f%n", conta.getSaldo());
    }
}
