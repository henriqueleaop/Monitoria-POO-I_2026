package revisao.q04;

/** Questão 4, versão corrigida. */
public class Q04 {

    public static void main(String[] args) {
        // Correção da linha 16: new Forma(...) não compila (classe abstrata).
        Forma f = new Quadrado(3);
        System.out.println(f.getNome() + " de área " + f.area());

        Desenhavel d = new Quadrado(2);
        d.desenhar();

        // Correção da linha 18: pelo tipo Desenhavel só se enxerga desenhar().
        // Para chamar area() é preciso uma referência do tipo Forma (ou Quadrado).
        if (d instanceof Forma) {
            Forma forma = (Forma) d;
            System.out.println("Área: " + forma.area());
        }
    }
}
