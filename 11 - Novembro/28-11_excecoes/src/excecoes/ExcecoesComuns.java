package excecoes;

/**
 * Exceções comuns da biblioteca Java. Todas são subclasses de
 * RuntimeException (não verificadas): o compilador não obriga a tratá-las,
 * porque normalmente indicam erro de lógica que deveria ser evitado.
 */
public class ExcecoesComuns {

    public static void executar() {
        divisaoPorZero();
        indiceForaDoVetor();
        referenciaNula();
        conversaoDeTexto();
        castInvalido();
        multiCatchEFinally();
    }

    // ArithmeticException: divisão inteira por zero.
    static void divisaoPorZero() {
        try {
            int total = 10;
            int pessoas = 0;
            int porPessoa = total / pessoas;          // lança aqui
            System.out.println("Nunca imprime: " + porPessoa);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
        // Curiosidade: com double não há exceção, o resultado é Infinity.
        System.out.println("10.0 / 0 = " + (10.0 / 0));
    }

    // ArrayIndexOutOfBoundsException: índices válidos vão de 0 a length - 1.
    static void indiceForaDoVetor() {
        int[] notas = {7, 8, 9};
        try {
            for (int i = 0; i <= notas.length; i++) {  // erro clássico: <=
                System.out.println("notas[" + i + "] = " + notas[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }

    // NullPointerException: chamar método em uma referência que não aponta para objeto.
    static void referenciaNula() {
        String nome = null;
        try {
            System.out.println(nome.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
        // Prevenção é melhor que tratamento:
        if (nome != null) {
            System.out.println(nome.length());
        } else {
            System.out.println("Verificando antes: nome é null, nada a fazer");
        }
    }

    // NumberFormatException: texto que não representa um número.
    static void conversaoDeTexto() {
        String[] entradas = {"42", "4.5", "quarenta"};
        for (String texto : entradas) {
            try {
                int valor = Integer.parseInt(texto);
                System.out.println("Convertido: " + valor);
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            }
        }
    }

    // ClassCastException: downcasting para um tipo que o objeto não é.
    // Liga com polimorfismo: por isso usamos instanceof antes do cast.
    static void castInvalido() {
        Object objeto = "sou uma String";
        try {
            Integer numero = (Integer) objeto;
            System.out.println(numero);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }
        if (objeto instanceof String texto) {
            System.out.println("Com instanceof: " + texto.toUpperCase());
        }
    }

    // Vários catch, multi-catch e finally.
    static void multiCatchEFinally() {
        String[] valores = {"10", "0", "abc"};
        for (String v : valores) {
            try {
                int divisor = Integer.parseInt(v);
                System.out.println("100 / " + divisor + " = " + (100 / divisor));
            } catch (NumberFormatException | ArithmeticException e) {
                // multi-catch: um bloco para tipos sem relação de herança
                System.out.println("Entrada inválida (" + e.getClass().getSimpleName() + ")");
            } finally {
                // executa sempre: com ou sem exceção
                System.out.println("  finally para \"" + v + "\"");
            }
        }
    }
}
