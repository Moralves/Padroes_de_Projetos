package factorymethod;

// ConcreteProduct 1
public class Caminhao implements Transporte {

    @Override
    public String entregar(String carga) {
        return "Caminhão entregando \"" + carga + "\" por rodovia.";
    }
}
