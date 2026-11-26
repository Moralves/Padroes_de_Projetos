package iterator;

// Interface Aggregate: toda coleção que pode fornecer um Iterador
public interface ColecaoCardapio {
    String getNome();
    Iterador<String> criarIterador();
}
