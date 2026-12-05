package revisao.estacionamento;

public abstract class Veiculo {

    private String placa;

    public Veiculo(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    /** Cada tipo de veículo tem sua regra: a subclasse é obrigada a implementar. */
    public abstract double tarifa(int horas);

    /** Método concreto que usa o abstrato: vale a tarifa do objeto real. */
    public String recibo(int horas) {
        return String.format("%s - %dh - R$ %.2f", placa, horas, tarifa(horas));
    }
}
