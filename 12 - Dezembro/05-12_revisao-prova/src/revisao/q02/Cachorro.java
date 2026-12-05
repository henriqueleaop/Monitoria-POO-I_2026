package revisao.q02;

public class Cachorro extends Animal {

    @Override
    public String som() {
        return "Au";
    }

    // método que só o Cachorro tem
    public String buscar() {
        return "Buscando a bolinha";
    }
}
