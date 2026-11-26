package templatemethod;

import java.util.ArrayList;
import java.util.List;

// Classe abstrata: define o esqueleto FIXO do algoritmo (Template Method)
public abstract class BebidaQuente {

    // TEMPLATE METHOD: é "final" para impedir que subclasses mudem a ordem das etapas
    public final List<String> preparar() {
        List<String> passos = new ArrayList<>();
        passos.add("1. [Fixo] " + ferverAgua());
        passos.add("2. [Subclasse] " + infundir());
        passos.add("3. [Fixo] " + despejarNaXicara());

        if (querAcompanhamento()) {
            passos.add("4. [Subclasse] " + adicionarAcompanhamento());
        } else {
            passos.add("4. [Hook] Sem acompanhamento.");
        }

        return passos;
    }

    // Passos comuns (já implementados na classe base para evitar repetição de código)
    private String ferverAgua() {
        return "Fervendo a água.";
    }

    private String despejarNaXicara() {
        return "Despejando a bebida na xícara.";
    }

    // Passos variáveis (cada subclasse é obrigada a implementar do seu jeito)
    protected abstract String infundir();

    protected abstract String adicionarAcompanhamento();

    // Hook (gancho opcional): subclasses podem sobrescrever se quiserem alterar esse comportamento
    protected boolean querAcompanhamento() {
        return true;
    }
}
