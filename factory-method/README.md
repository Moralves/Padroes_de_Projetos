# Padrão de Projeto Factory Method em Java 21

Exemplo clássico de **Factory Method** (Criacional - GoF): `Logistica` declara o método fábrica `criarTransporte()` e deixa para as subclasses (`LogisticaTerrestre` e `LogisticaMaritima`) decidirem qual objeto concreto (`Caminhao` ou `Navio`) será instanciado.

## Arquivos

- `src/factorymethod/Transporte.java`: interface comum dos produtos (*Product*).
- `src/factorymethod/Caminhao.java` e `Navio.java`: produtos concretos (*ConcreteProduct*).
- `src/factorymethod/Logistica.java`: classe criadora abstrata com `criarTransporte()` (*Creator*).
- `src/factorymethod/LogisticaTerrestre.java` e `LogisticaMaritima.java`: criadores concretos (*ConcreteCreator*).
- `src/factorymethod/Main.java`: interface gráfica simples em Swing.

## Como executar

### Pelo terminal (Java 21 ou superior)
```bash
javac --release 21 -d out src/factorymethod/*.java
java -cp out factorymethod.Main
```

### Pela IDE
Abra a pasta `factory-method`, abra `src/factorymethod/Main.java` e clique em **Run**.
