package factorymethod;

// ConcreteProduct 2
public class Navio implements Transporte {

    @Override
    public String entregar(String carga) {
        return "Navio entregando \"" + carga + "\" por via marítima.";
    }
}
