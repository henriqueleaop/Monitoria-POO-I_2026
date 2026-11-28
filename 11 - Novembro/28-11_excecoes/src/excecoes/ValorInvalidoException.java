package excecoes;

/**
 * Exceção personalizada NÃO VERIFICADA: herda de RuntimeException.
 * Representa uso incorreto do método (argumento inválido), um erro de quem
 * chamou. O compilador não obriga a tratá-la.
 */
public class ValorInvalidoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}
