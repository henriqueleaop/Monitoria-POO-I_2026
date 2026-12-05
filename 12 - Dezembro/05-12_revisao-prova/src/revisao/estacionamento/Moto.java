package revisao.estacionamento;

// Moto não assina Lavavel: não usa o serviço de lavagem
public class Moto extends Veiculo {

    public Moto(String placa) {
        super(placa);
    }

    @Override
    public double tarifa(int horas) {
        return 3.0 * horas;
    }
}
