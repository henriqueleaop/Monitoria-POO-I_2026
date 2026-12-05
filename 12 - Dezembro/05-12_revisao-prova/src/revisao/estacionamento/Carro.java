package revisao.estacionamento;

public class Carro extends Veiculo implements Lavavel {

    public Carro(String placa) {
        super(placa);
    }

    @Override
    public double tarifa(int horas) {
        return 5.0 * horas;
    }

    @Override
    public double precoLavagem() {
        return 30.0;
    }
}
