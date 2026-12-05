package revisao.estacionamento;

/** Questão 5: classe abstrata + interface + polimorfismo. */
public class Q05 {

    public static void main(String[] args) {
        Veiculo[] patio = {
            new Carro("ABC1D23"),
            new Moto("MOT0A12"),
            new Caminhao("CAM9Z88"),
            new Carro("XYZ4E56")
        };
        int[] horas = {3, 2, 4, 1};

        double total = 0;
        for (int i = 0; i < patio.length; i++) {
            System.out.println(patio[i].recibo(horas[i]));
            total += patio[i].tarifa(horas[i]);   // cada objeto usa a própria regra
        }
        System.out.printf("Total das tarifas: R$ %.2f%n", total);

        double lavagens = 0;
        for (Veiculo v : patio) {
            if (v instanceof Lavavel) {            // só quem assinou o contrato
                Lavavel l = (Lavavel) v;
                lavagens += l.precoLavagem();
            }
        }
        System.out.printf("Total se todos os laváveis forem lavados: R$ %.2f%n", lavagens);
    }
}
