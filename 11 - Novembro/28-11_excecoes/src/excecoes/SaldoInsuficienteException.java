package excecoes;

/**
 * Exceção personalizada VERIFICADA: herda de Exception.
 * Representa uma situação de negócio esperada, da qual quem chama pode se
 * recuperar (por exemplo, oferecendo um valor menor). Por isso o compilador
 * obriga a tratá-la ou declará-la.
 */
public class SaldoInsuficienteException extends Exception {

    private static final long serialVersionUID = 1L;

    private final double saldo;
    private final double valorPedido;

    public SaldoInsuficienteException(double saldo, double valorPedido) {
        super(String.format("Saldo insuficiente: saldo R$ %.2f, saque de R$ %.2f",
                saldo, valorPedido));
        this.saldo = saldo;
        this.valorPedido = valorPedido;
    }

    public double getFalta() {
        return valorPedido - saldo;
    }
}
