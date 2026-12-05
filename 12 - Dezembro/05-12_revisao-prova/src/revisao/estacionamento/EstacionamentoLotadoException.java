package revisao.estacionamento;

// extends Exception: verificada (checked). Quem chama entrar() é obrigado a tratar.
public class EstacionamentoLotadoException extends Exception {

    private static final long serialVersionUID = 1L;

    public EstacionamentoLotadoException(String mensagem) {
        super(mensagem);
    }
}
