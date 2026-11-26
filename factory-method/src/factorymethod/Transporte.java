package factorymethod;

// Interface Product: define o contrato comum dos objetos que a fábrica vai criar
public interface Transporte {
    String entregar(String carga);
}
