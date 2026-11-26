# Padrão de Projeto Adapter em Java 21

Exemplo simples de **Adapter** (Estrutural - GoF): adapta um sistema legado de cobrança (`GatewayAntigo`), que recebe valores em centavos (`int`), para a interface `Pagamento`, que o nosso sistema espera receber em reais (`double`).

## Arquivos

- `src/adapter/Pagamento.java`: interface esperada pelo cliente (*Target*).
- `src/adapter/GatewayAntigo.java`: classe legada incompatível (*Adaptee*).
- `src/adapter/AdaptadorGateway.java`: tradutor que implementa `Pagamento` e usa `GatewayAntigo` (*Adapter*).
- `src/adapter/Main.java`: interface gráfica simples em Swing (*Client*).

## Como executar

### Pelo terminal (Java 21 ou superior)
```bash
javac --release 21 -d out src/adapter/*.java
java -cp out adapter.Main
```

### Pela IDE
Abra a pasta `adapter`, abra `src/adapter/Main.java` e clique em **Run**.
