package templatemethod;

// Subclasse 2: só implementa as partes que mudam no preparo do Chá
public class Cha extends BebidaQuente {

    private final boolean comAcompanhamento;

    public Cha(boolean comAcompanhamento) {
        this.comAcompanhamento = comAcompanhamento;
    }

    @Override
    protected String infundir() {
        return "Mergulhando o saquinho de chá na água quente.";
    }

    @Override
    protected String adicionarAcompanhamento() {
        return "Adicionando gotas de limão.";
    }

    @Override
    protected boolean querAcompanhamento() {
        return comAcompanhamento;
    }
}
