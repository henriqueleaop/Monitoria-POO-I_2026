package revisao.q06;

/** Questão 6: acompanhe o fluxo do try/catch/finally. */
public class Q06 {

    public static int dividir(int a, int b) {
        try {
            System.out.println("A");
            int r = a / b;
            System.out.println("B");
            return r;
        } catch (ArithmeticException e) {
            System.out.println("C");
            return -1;
        } finally {
            System.out.println("D");   // executa mesmo com return no try ou no catch
        }
    }

    public static void main(String[] args) {
        System.out.println("--- a)");
        System.out.println(dividir(10, 2));   // A B D 5
        System.out.println("--- b)");
        System.out.println(dividir(10, 0));   // A C D -1

        System.out.println("--- c)");
        int[] v = {1, 2, 3};
        String s = null;
        try {
            System.out.println(v[1]);           // 2
            System.out.println(s.length());     // NullPointerException: o resto do try é pulado
            System.out.println(v[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice");
        } catch (RuntimeException e) {
            System.out.println("Runtime: " + e.getClass().getSimpleName());
        } finally {
            System.out.println("Fim");
        }
        System.out.println("Depois");
    }
}
