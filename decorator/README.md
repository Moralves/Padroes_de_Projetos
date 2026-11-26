# Padrão de Projeto Decorator em Java 21

Exemplo clássico do livro *Use a Cabeça! Padrões de Projetos* (Cap. 3 — Cafeteria) para o padrão **Decorator** (Estrutural - GoF): permite adicionar ingredientes (`Leite`, `Chocolate`, `Chantilly`) dinamicamente em um `CafeSimples` embrulhando objetos em tempo de execução, sem criar explosão de subclasses.

## Arquivos

- `src/decorator/Bebida.java`: interface comum (*Component*).
- `src/decorator/CafeSimples.java`: bebida base (*ConcreteComponent*).
- `src/decorator/AdicionalDecorator.java`: decorador abstrato (*Decorator*).
- `src/decorator/Leite.java`, `Chocolate.java` e `Chantilly.java`: decoradores concretos (*ConcreteDecorator*).
- `src/decorator/Main.java`: interface gráfica simples em Swing.

## Como executar

### Pelo terminal (Java 21 ou superior)
```bash
javac --release 21 -d out src/decorator/*.java
java -cp out decorator.Main
```

### Pela IDE
Abra a pasta `decorator`, abra `src/decorator/Main.java` e clique em **Run**.
