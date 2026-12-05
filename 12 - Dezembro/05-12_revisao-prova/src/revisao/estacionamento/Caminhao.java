package revisao.estacionamento;

public class Caminhao extends Veiculo implements Lavavel {

    public Caminhao(String placa) {
        super(placa);
    }

    @Override
    public double tarifa(int horas) {
        return 20.0 + 10.0 * horas;   // taxa fixa + valor por hora
    }

    @Override
    public double precoLavagem() {
        return 80.0;
    }
}
