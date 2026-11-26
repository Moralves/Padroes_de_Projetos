package adapter;

// Classe Adapter: implementa a interface esperada (Pagamento) e traduz a chamada para o GatewayAntigo
public class AdaptadorGateway implements Pagamento {

    // Composição (Object Adapter - recomendado pelo GoF)
    private final GatewayAntigo gatewayAntigo;

    public AdaptadorGateway(GatewayAntigo gatewayAntigo) {
        this.gatewayAntigo = gatewayAntigo;
    }

    @Override
    public String pagar(double valorEmReais) {
        // Traduz reais (double) para centavos (int), que é o formato do sistema antigo
        int centavos = (int) Math.round(valorEmReais * 100);
        return gatewayAntigo.realizarCobranca(centavos);
    }
}
