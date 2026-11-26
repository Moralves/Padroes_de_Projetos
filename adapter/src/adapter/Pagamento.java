package adapter;

// Interface Target: é o contrato que o nosso sistema espera usar
public interface Pagamento {
    String pagar(double valorEmReais);
}
