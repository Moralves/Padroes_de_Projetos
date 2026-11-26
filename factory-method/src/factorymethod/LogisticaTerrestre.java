package factorymethod;

// ConcreteCreator 1: sobrescreve o Factory Method para criar Caminhao
public class LogisticaTerrestre extends Logistica {

    @Override
    protected Transporte criarTransporte() {
        return new Caminhao();
    }
}
