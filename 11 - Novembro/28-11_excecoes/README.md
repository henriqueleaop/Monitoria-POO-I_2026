# Monitoria de 28/11 — Tratamento de exceções

Exemplos de **tratamento de exceções em Java**: exceções comuns da biblioteca, exceções verificadas (*checked*: o compilador verifica se foram tratadas ou declaradas com `throws`) e exceções personalizadas, criadas para uma `ContaBancaria`. Execute `excecoes.Main` para ver as quatro partes em sequência; `EntradaSegura` é um exemplo interativo com o próprio `main` (no NetBeans, clique com o botão direito no arquivo e escolha **Run File**, ou use Shift+F6).

## Onde está o código

```text
src/excecoes/Main.java                         roteiro: executa as partes 1 a 4
src/excecoes/ExcecoesComuns.java               parte 1
src/excecoes/ExcecoesVerificadas.java          parte 2
src/excecoes/SaldoInsuficienteException.java   parte 3 (verificada)
src/excecoes/ValorInvalidoException.java       parte 3 (não verificada)
src/excecoes/ContaBancaria.java                parte 3
src/excecoes/ExcecoesPersonalizadas.java       parte 3
src/excecoes/Propagacao.java                   parte 4
src/excecoes/EntradaSegura.java                extra, interativo
```

## Hierarquia

```text
Throwable
├── Error                      (falhas da JVM: não tratar)
└── Exception                  ← VERIFICADAS: tratar ou declarar com throws
    ├── IOException
    │   └── FileNotFoundException
    ├── InterruptedException
    ├── SaldoInsuficienteException   (criada no exemplo)
    └── RuntimeException       ← NÃO VERIFICADAS: o compilador não obriga
        ├── ArithmeticException
        ├── NullPointerException
        ├── ClassCastException
        ├── IndexOutOfBoundsException → ArrayIndexOutOfBoundsException
        ├── IllegalArgumentException  → NumberFormatException
        └── ValorInvalidoException    (criada no exemplo)
```

## Conceitos trabalhados

1. **Exceções comuns** (`ExcecoesComuns`): `ArithmeticException`, índice fora do vetor (o erro de usar `<=` no `for`), `NullPointerException`, `NumberFormatException` e `ClassCastException`, com o `instanceof` visto em polimorfismo; vários `catch`, multi-catch e `finally`.
2. **Exceções verificadas** (`ExcecoesVerificadas`): `FileNotFoundException`/`IOException` e `InterruptedException`; `throws`, ordem dos `catch` (subclasse antes da superclasse) e try-with-resources.
3. **Exceções personalizadas** (`ContaBancaria` e `ExcecoesPersonalizadas`): exceção verificada (`extends Exception`) e não verificada (`extends RuntimeException`); diferença entre `throw` e `throws`; exceção com informação extra (`getFalta()`); `catch (RuntimeException e)` capturando subclasses.
4. **Propagação** (`Propagacao`): a exceção sobe pela pilha de chamadas até encontrar um `catch`; encadeamento com `getCause()`; leitura do stack trace.
5. **Entrada segura** (`EntradaSegura`): `InputMismatchException` com `Scanner`, repetição até a entrada ser válida e por que `sc.nextLine()` evita um laço infinito.

### Quando usar cada uma

- Verificada: situação esperada, da qual quem chama pode se recuperar (arquivo ausente, saldo insuficiente).
- Não verificada: erro de programação ou argumento inválido (índice errado, valor negativo, `null`).
- Quando for possível, verifique antes (`if (nome != null)`, `instanceof`) em vez de usar exceção como `if`. Não deixe `catch` vazio.

## Para praticar

Primeiro, modifique os exemplos e observe o que acontece:

1. Apague o `try/catch` de `conta.sacar(500)` em `ExcecoesPersonalizadas`: o código não compila (exceção verificada). Faça o mesmo com `conta.depositar(-50)`: compila, mas o programa encerra ao executar (não verificada).
2. Em `ExcecoesVerificadas`, coloque o `catch (IOException e)` antes do `catch (FileNotFoundException e)`: erro de compilação, porque o segundo bloco nunca seria alcançado.
3. Remova `sc.nextLine()` em `EntradaSegura` e digite uma letra: laço infinito.
4. Em `Propagacao`, retire o `try/catch` de `executar()` para ver o stack trace completo e o programa encerrar.

Depois, implemente:

5. Em `ContaBancaria`, crie `transferir(ContaBancaria destino, double valor)`, que lance `SaldoInsuficienteException` e não altere nenhuma das contas se falhar.
6. Crie `ContaBloqueadaException` (verificada) e um atributo `bloqueada`; `sacar` e `depositar` devem lançá-la quando a conta estiver bloqueada.
7. Leia do teclado as notas de um vetor de 3 posições, tratando `InputMismatchException` e rejeitando notas fora de 0 a 10 com uma exceção personalizada.

## Executar

Abra a pasta no NetBeans (**File → Open Project**) com JDK 25 e execute o projeto. Trecho da saída de `Main`:

```text
==== 1. Exceções comuns (não verificadas, unchecked) ====
ArithmeticException: / by zero
...
==== 3. Exceções personalizadas ====
Conta de Ana com R$ 100,00
Saque de R$ 30,00 ok. Saldo: R$ 70,00
Saldo insuficiente: saldo R$ 70,00, saque de R$ 500,00
Faltam R$ 430,00
...
==== Fim: o programa chegou até aqui sem quebrar ====
```

Os valores em reais aparecem com vírgula ou ponto conforme a configuração regional do computador.
