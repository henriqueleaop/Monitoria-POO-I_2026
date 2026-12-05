package revisao.estacionamento;

public class VeiculoNaoEncontradoException extends Exception {

    private static final long serialVersionUID = 1L;

    public VeiculoNaoEncontradoException(String placa) {
        super("Veículo " + placa + " não está no estacionamento");
    }
}
