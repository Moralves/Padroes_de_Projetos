package iterator;

// Coleção 2: guarda os itens internamente em um vetor fixo (String[])
public class CardapioRestaurante implements ColecaoCardapio {

    private final String[] pratos = {
            "Prato Feito - R$ 24,00",
            "Lasanha Bolonhesa - R$ 29,00",
            "Filé à Parmegiana - R$ 35,00",
            "Salada Completa - R$ 20,00"
    };

    @Override
    public String getNome() {
        return "Restaurante (usa vetor String[])";
    }

    @Override
    public Iterador<String> criarIterador() {
        return new IteradorVetor();
    }

    // Iterador concreto encapsulado: percorre o vetor sem expor o array para fora
    private class IteradorVetor implements Iterador<String> {
        private int indice = 0;

        @Override
        public boolean temProximo() {
            return indice < pratos.length;
        }

        @Override
        public String proximo() {
            return pratos[indice++];
        }
    }
}
