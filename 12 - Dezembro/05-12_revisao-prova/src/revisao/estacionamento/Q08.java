package revisao.estacionamento;

/** Questão 8: exceções no estacionamento. */
public class Q08 {

    public static void main(String[] args) {
        Estacionamento e = new Estacionamento(2);

        try {
            e.entrar(new Carro("ABC1D23"));
            e.entrar(new Moto("MOT0A12"));
            e.entrar(new Caminhao("CAM9Z88"));   // terceira entrada: lotado
            System.out.println("Esta linha não é impressa");
        } catch (EstacionamentoLotadoException ex) {
            System.out.println("Erro: " + ex.getMessage());
        } finally {
            System.out.println("Vagas ocupadas: " + e.getOcupadas() + "/" + e.getCapacidade());
        }

        try {
            System.out.printf("Pagou R$ %.2f%n", e.sair("ABC1D23", 3));
            System.out.printf("Pagou R$ %.2f%n", e.sair("ZZZ0000", 1));   // não está lá
        } catch (VeiculoNaoEncontradoException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }

        try {
            e.sair("MOT0A12", 0);   // horas inválidas: não verificada
        } catch (IllegalArgumentException ex) {
            System.out.println("Erro: " + ex.getMessage());
        } catch (VeiculoNaoEncontradoException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
        System.out.println("Vagas ocupadas: " + e.getOcupadas() + "/" + e.getCapacidade());
    }
}
