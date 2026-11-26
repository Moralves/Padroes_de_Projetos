# Padrão de Projeto Iterator em Java 21

Exemplo clássico do livro *Use a Cabeça! Padrões de Projetos* (Cap. 9) para o padrão **Iterator** (Comportamental - GoF): percorre dois cardápios com estruturas internas diferentes (`ArrayList` e vetor `String[]`) usando a mesma interface `Iterador`, sem expor a estrutura interna.

## Arquivos

- `src/iterator/Iterador.java`: interface com `temProximo()` e `proximo()`.
- `src/iterator/ColecaoCardapio.java`: interface comum das coleções (*Aggregate*).
- `src/iterator/CardapioLanchonete.java`: armazena itens em `ArrayList`.
- `src/iterator/CardapioRestaurante.java`: armazena itens em vetor fixo `String[]`.
- `src/iterator/Main.java`: interface gráfica simples em Swing que percorre os dois do mesmo jeito.

## Como executar

### Pelo terminal (Java 21 ou superior)
```bash
javac --release 21 -d out src/iterator/*.java
java -cp out iterator.Main
```

### Pela IDE
Abra a pasta `iterator`, abra `src/iterator/Main.java` e clique em **Run**.
