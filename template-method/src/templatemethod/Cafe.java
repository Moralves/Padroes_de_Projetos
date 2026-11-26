package templatemethod;

// Subclasse 1: só implementa as partes que mudam no preparo do Café
public class Cafe extends BebidaQuente {

    private final boolean comAcompanhamento;

    public Cafe(boolean comAcompanhamento) {
        this.comAcompanhamento = comAcompanhamento;
    }

    @Override
    protected String infundir() {
        return "Passando o pó de café no filtro.";
    }

    @Override
    protected String adicionarAcompanhamento() {
        return "Adicionando açúcar e leite.";
    }

    @Override
    protected boolean querAcompanhamento() {
        return comAcompanhamento;
    }
}
