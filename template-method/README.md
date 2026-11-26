# Padrão de Projeto Template Method em Java 21

Exemplo clássico do livro *Use a Cabeça! Padrões de Projetos* (Cap. 8) para **Template Method** (Comportamental - GoF): `BebidaQuente` define a sequência fixa (`final`) de preparo, enquanto `Cafe` e `Cha` implementam apenas os passos que variam.

## Arquivos

- `src/templatemethod/BebidaQuente.java`: classe abstrata com o método `final preparar()` e o *hook* `querAcompanhamento()`.
- `src/templatemethod/Cafe.java`: implementa `infundir()` e `adicionarAcompanhamento()` para café.
- `src/templatemethod/Cha.java`: implementa `infundir()` e `adicionarAcompanhamento()` para chá.
- `src/templatemethod/Main.java`: interface gráfica simples em Swing.

## Como executar

### Pelo terminal (Java 21 ou superior)
```bash
javac --release 21 -d out src/templatemethod/*.java
java -cp out templatemethod.Main
```

### Pela IDE
Abra a pasta `template-method`, abra `src/templatemethod/Main.java` e clique em **Run**.
