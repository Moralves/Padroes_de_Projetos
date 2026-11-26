package singleton;

import java.util.ArrayList;
import java.util.List;

// Classe Singleton: garante que exista apenas UMA fila de impressão no sistema
public final class FilaImpressao {

    // 1. Guarda a única instância da classe
    private static FilaImpressao instancia;

    // Lista de documentos compartilhada entre todos os computadores (atributo de instância, não static)
    private final List<String> documentos = new ArrayList<>();

    // 2. Construtor privado impede usar "new FilaImpressao()" fora desta classe
    private FilaImpressao() {
    }

    // 3. Método público que cria (só na 1ª vez) e retorna a mesma instância (synchronized = seguro para threads)
    public static synchronized FilaImpressao getInstance() {
        if (instancia == null) {
            instancia = new FilaImpressao();
        }
        return instancia;
    }

    public void adicionar(String documento) {
        documentos.add(documento);
    }

    public String imprimirProximo() {
        if (documentos.isEmpty()) {
            return null;
        }
        return documentos.removeFirst(); // removeFirst() do Java 21
    }

    public List<String> getDocumentos() {
        return List.copyOf(documentos);
    }
}
