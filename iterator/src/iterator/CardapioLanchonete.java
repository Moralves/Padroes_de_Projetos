package iterator;

import java.util.ArrayList;
import java.util.List;

// Coleção 1: guarda os itens internamente em um ArrayList
public class CardapioLanchonete implements ColecaoCardapio {

    private final List<String> itens = new ArrayList<>();

    public CardapioLanchonete() {
        itens.add("X-Burguer - R$ 18,00");
        itens.add("Batata Frita - R$ 12,00");
        itens.add("Suco Natural - R$ 8,00");
    }

    @Override
    public String getNome() {
        return "Lanchonete (usa ArrayList)";
    }

    @Override
    public Iterador<String> criarIterador() {
        return new IteradorLista();
    }

    // Iterador concreto encapsulado: percorre o ArrayList sem expor a lista para fora
    private class IteradorLista implements Iterador<String> {
        private int posicao = 0;

        @Override
        public boolean temProximo() {
            return posicao < itens.size();
        }

        @Override
        public String proximo() {
            return itens.get(posicao++);
        }
    }
}
