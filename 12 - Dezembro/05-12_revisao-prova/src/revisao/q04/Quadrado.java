package revisao.q04;

public class Quadrado extends Forma implements Desenhavel {

    private double lado;

    public Quadrado(double lado) {
        // Correção da linha 12: Forma só tem o construtor Forma(String),
        // então a subclasse precisa chamá-lo com super(...)
        super("Quadrado");
        this.lado = lado;
    }

    @Override
    public double area() {
        return lado * lado;
    }

    // Correção da linha 14: quem assina a interface implementa todos os métodos
    @Override
    public void desenhar() {
        System.out.println("Desenhando um quadrado de lado " + lado);
    }
}
