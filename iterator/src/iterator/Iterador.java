package iterator;

// Interface Iterator: define a forma padrão de percorrer qualquer coleção
public interface Iterador<T> {
    boolean temProximo();
    T proximo();
}
