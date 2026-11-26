package adapter;

// Classe Adaptee: biblioteca ou sistema legado incompatível (não podemos alterar)
// Repare que o método tem outro nome e espera o valor em CENTAVOS (int), não em reais (double)
public class GatewayAntigo {

    public String realizarCobranca(int valorEmCentavos) {
        return "GatewayAntigo cobrou " + valorEmCentavos + " centavos com sucesso.";
    }
}
