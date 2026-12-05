package revisao.q02;

/**
 * Questão 2: o que cada item imprime? Os itens que não compilam ficam
 * comentados; tire o comentário para ver a mensagem do compilador.
 */
public class Q02 {

    public static void main(String[] args) {
        Animal a = new Cachorro();   // upcasting: tipo declarado Animal, objeto Cachorro
        Animal g = new Gato();

        System.out.println("a) " + a.som());          // Au: vale o objeto real
        System.out.println("b) " + a.apresentar());   // Sou um animal e faço Au
        System.out.println("c) " + g.apresentar());   // Sou um gato. Sou um animal e faço Miau

        // d) NÃO COMPILA: o tipo declarado (Animal) não tem buscar()
        // System.out.println(a.buscar());

        System.out.println("e) " + ((Cachorro) a).buscar());   // downcasting válido: o objeto é Cachorro

        try {
            Cachorro c = (Cachorro) g;   // f) compila, mas o objeto é Gato
            System.out.println(c.som());
        } catch (ClassCastException e) {
            System.out.println("f) ClassCastException");
        }

        System.out.println("g) " + (g instanceof Animal) + " " + (g instanceof Cachorro));   // true false

        // h) NÃO COMPILA: um Animal qualquer não é necessariamente um Cachorro
        // Cachorro c2 = new Animal();

        System.out.print("i) ");
        Animal[] bichos = {new Cachorro(), new Gato(), new Animal()};
        for (Animal b : bichos) {
            System.out.print(b.som() + " ");   // Au Miau ...
        }
        System.out.println();
    }
}
