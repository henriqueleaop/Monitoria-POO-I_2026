package revisao.estacionamento;

public class Estacionamento {

    private Veiculo[] vagas;
    private int ocupadas;

    public Estacionamento(int capacidade) {
        vagas = new Veiculo[capacidade];
        ocupadas = 0;
    }

    public int getOcupadas() {
        return ocupadas;
    }

    public int getCapacidade() {
        return vagas.length;
    }

    public void entrar(Veiculo v) throws EstacionamentoLotadoException {
        if (ocupadas == vagas.length) {
            throw new EstacionamentoLotadoException("Sem vagas para " + v.getPlaca());
        }
        vagas[ocupadas] = v;
        ocupadas++;
    }

    public double sair(String placa, int horas) throws VeiculoNaoEncontradoException {
        // validar ANTES de alterar o vetor: se der erro, nada muda
        if (horas <= 0) {
            throw new IllegalArgumentException("Horas inválidas: " + horas);
        }
        for (int i = 0; i < ocupadas; i++) {
            if (vagas[i].getPlaca().equals(placa)) {   // String: equals, não ==
                double valor = vagas[i].tarifa(horas);
                // tira da vaga: o último ocupa o lugar do que saiu
                vagas[i] = vagas[ocupadas - 1];
                vagas[ocupadas - 1] = null;
                ocupadas--;
                return valor;
            }
        }
        throw new VeiculoNaoEncontradoException(placa);
    }
}
