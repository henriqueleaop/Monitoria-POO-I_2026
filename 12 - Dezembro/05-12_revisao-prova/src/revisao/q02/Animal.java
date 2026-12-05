package revisao.q02;

public class Animal {

    public String som() {
        return "...";
    }

    public String apresentar() {
        // som() é chamado no objeto real: se for um Cachorro, executa o som() de Cachorro
        return "Sou um animal e faço " + som();
    }
}
