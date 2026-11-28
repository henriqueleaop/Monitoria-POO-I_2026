package excecoes;

/**
 * Classe de domínio que usa as duas exceções personalizadas.
 * Repare que o encapsulamento é protegido por exceções: o saldo nunca fica
 * em um estado inválido.
 */
public class ContaBancaria {

    private final String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("Titular obrigatório");
        }
        validarValor(saldoInicial);
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        validarValor(valor);                       // pode lançar ValorInvalidoException
        saldo += valor;
    }

    // "throws" é obrigatório aqui, porque SaldoInsuficienteException é verificada.
    public void sacar(double valor) throws SaldoInsuficienteException {
        validarValor(valor);
        if (valor > saldo) {
            throw new SaldoInsuficienteException(saldo, valor);
        }
        saldo -= valor;
    }

    private void validarValor(double valor) {
        if (valor < 0) {
            throw new ValorInvalidoException("Valor negativo não é permitido: " + valor);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}
