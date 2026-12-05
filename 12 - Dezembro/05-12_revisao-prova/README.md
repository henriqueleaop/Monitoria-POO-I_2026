# Monitoria de 05/12 — Revisão para a prova

Lista de revisão com os conteúdos depois da primeira prova: **polimorfismo**, **classe abstrata e interface** e **tratamento de exceções**. O enunciado está em `enunciado.pdf` e as respostas em `gabarito.pdf`. Tente resolver no papel antes de executar.

## Onde está o código

```text
src/revisao/Main.java                     executa as questões 2, 4, 5, 6 e 8 em sequência
src/revisao/q02/                          questão 2: Animal, Cachorro, Gato e os itens
src/revisao/q04/                          questão 4: versão corrigida do código com erros
src/revisao/q06/Q06.java                  questão 6: fluxo do try/catch/finally
src/revisao/estacionamento/               questões 5 e 8
    Lavavel.java                          interface
    Veiculo.java                          classe abstrata
    Carro.java, Moto.java, Caminhao.java  subclasses
    Estacionamento.java                   vetor de vagas, throw e throws
    EstacionamentoLotadoException.java    exceção verificada
    VeiculoNaoEncontradoException.java    exceção verificada
    Q05.java, Q08.java                    programas das questões
```

Cada `Qxx.java` tem o próprio `main`: no NetBeans, clique com o botão direito no arquivo e escolha **Run File** (Shift+F6).

## Resumo para a prova

- **Polimorfismo:** o tipo declarado decide o que pode ser chamado (compilação); o objeto real decide qual versão executa. Downcast incompatível compila, mas lança `ClassCastException`; confira antes com `instanceof`.
- **Sobrecarga × sobrescrita:** sobrecarga muda os parâmetros; sobrescrita repete a assinatura na subclasse. `@Override` faz o compilador conferir.
- **Classe abstrata:** não tem `new`; pode ter atributos, construtor e métodos com corpo; método abstrato não tem corpo e obriga as subclasses concretas. Uma classe só estende uma.
- **Interface:** contrato de comportamento; só constantes; `implements` vem depois do `extends`; uma classe pode implementar várias.
- **Exceções:** verificadas (`extends Exception`) precisam de `try/catch` ou `throws`; não verificadas (`extends RuntimeException`) não. `catch` da subclasse antes da superclasse. `finally` executa sempre, até com `return`. `throw` lança (dentro do método); `throws` avisa (na assinatura).

## Para praticar mais

- Exercício de fixação da Aula 09 (conta de luz e contrato `Pagavel`).
- Exercícios 1 e 2 da Aula 10 (calculadora segura e `NotaInvalidaException`).
- Lista 02 de Polimorfismo (pasta `10 - Outubro/24-10_formas-geometricas`).
- No estacionamento: crie `Van` (R$ 7,00 por hora, lavagem R$ 50,00) sem alterar o `for` de `Q05`, e uma `PlacaInvalidaException` para placas com tamanho diferente de 7.

## Executar

Abra a pasta no NetBeans (**File → Open Project**) com JDK 25 e execute o projeto (`revisao.Main`).
