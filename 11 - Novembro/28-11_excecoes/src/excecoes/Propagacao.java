package excecoes;

/**
 * Propagação: a exceção sobe pela pilha de chamadas até encontrar um catch.
 * Se nenhum método tratar, o main termina e o Java imprime o stack trace.
 *
 *   executar() -> processarPedido() -> calcularDesconto()
 */
public class Propagacao {

    public static void executar() {
        try {
            processarPedido("abc");
        } catch (PedidoInvalidoException e) {;
            System.out.println("Tratada no executar(): " + e.getMessage());
            System.out.println("Causa original: " + e.getCause());   // encadeamento
        }
        
        // Mostra o caminho percorrido pela exceção, sem encerrar o programa.
        try {
            calcularDesconto("xyz");
        } catch (NumberFormatException e) {
            System.out.println("Pilha de chamadas (topo primeiro):");
            for (StackTraceElement passo : e.getStackTrace()) {
                if (passo.getClassName().startsWith("excecoes")) {
                    System.out.println("  " + passo.getMethodName() + " (linha " + passo.getLineNumber() + ")");
                }
            }
        }
    }

    // Captura a exceção técnica e lança outra com significado para o sistema,
    // guardando a original como causa.
    static void processarPedido(String codigoDesconto) throws PedidoInvalidoException {
        try {
            int desconto = calcularDesconto(codigoDesconto);
            System.out.println("Desconto: " + desconto + "%");
        } catch (NumberFormatException e) {
            throw new PedidoInvalidoException("Código de desconto inválido: " + codigoDesconto, e);
        }
    }

    // Não trata nada: a NumberFormatException sobe para quem chamou.
    static int calcularDesconto(String codigo) {
        return Integer.parseInt(codigo);
    }

    // Exceção verificada aninhada, só para este exemplo.
    static class PedidoInvalidoException extends Exception {
        private static final long serialVersionUID = 1L;

        PedidoInvalidoException(String mensagem, Throwable causa) {
            super(mensagem, causa);
        }
    }
}
