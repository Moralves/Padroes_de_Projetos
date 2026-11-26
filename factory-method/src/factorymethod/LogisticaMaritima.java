package factorymethod;

// ConcreteCreator 2: sobrescreve o Factory Method para criar Navio
public class LogisticaMaritima extends Logistica {

    @Override
    protected Transporte criarTransporte() {
        return new Navio();
    }
}
