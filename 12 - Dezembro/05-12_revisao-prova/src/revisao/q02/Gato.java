package revisao.q02;

public class Gato extends Animal {

    @Override
    public String som() {
        return "Miau";
    }

    @Override
    public String apresentar() {
        return "Sou um gato. " + super.apresentar();
    }
}
