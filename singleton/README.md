# Exemplo Simples de Singleton em Java 21

Simulação básica de uma **Fila de Impressão** compartilhada entre dois computadores para demonstrar o padrão de projeto **Singleton**.

## Estrutura (apenas 2 classes)

- `src/singleton/FilaImpressao.java`: a classe Singleton (atributo `static`, construtor `private` e método `getInstance()`).
- `src/singleton/Main.java`: interface gráfica em Swing que abre duas janelas (`Computador 1` e `Computador 2`) usando `FilaImpressao.getInstance()`.

> **Por que 2 classes?** Porque o construtor `private` da classe `FilaImpressao` só impede o uso de `new FilaImpressao()` quando chamado de **outra classe** (`Main`). Com 2 classes já é o mínimo necessário para demonstrar o padrão corretamente.

## Como executar

### Pelo terminal (Java 21 ou superior)

1. Compile os arquivos:
   ```bash
   javac --release 21 -d out src/singleton/*.java
   ```
2. Execute a aplicação:
   ```bash
   java -cp out singleton.Main
   ```

### Por uma IDE (IntelliJ IDEA, Eclipse, VS Code ou NetBeans)

1. Abra a pasta do projeto na IDE.
2. Abra o arquivo `src/singleton/Main.java`.
3. Clique em **Run** (Executar).

## O que mostrar na apresentação

1. As duas janelas exibem exatamente o **mesmo código de instância** no topo (ex.: `singleton.FilaImpressao@...`).
2. Ao enviar um documento no **Computador 1**, ele aparece na mesma hora na fila do **Computador 2**.
3. Ao clicar em **Imprimir próximo** no **Computador 2**, o documento sai das duas janelas.
4. O botão **Testar (`f1 == f2`)** comprova que duas chamadas a `getInstance()` retornam exatamente o mesmo objeto na memória (`true`).
