package revisao.q04;

public abstract class Forma {

    private String nome;

    public Forma(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Correção da linha 4: método abstrato não tem corpo, termina em ;
    public abstract double area();
}
