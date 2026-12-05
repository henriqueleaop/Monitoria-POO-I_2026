package revisao.q04;

public interface Desenhavel {

    // Correção da linha 7: interface não tem atributo de instância.
    // Só pode ter constantes, que já são public static final:
    int COR_PADRAO = 0;

    void desenhar();   // public e abstract, mesmo sem escrever
}
