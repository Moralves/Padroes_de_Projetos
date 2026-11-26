package factorymethod;

// Classe Creator abstrata: declara o Factory Method e usa o produto sem saber qual classe concreta é
public abstract class Logistica {

    // FACTORY METHOD: as subclasses decidem qual Transporte instanciar
    protected abstract Transporte criarTransporte();

    // Lógica de negócio que funciona com qualquer Transporte criado pelas subclasses
    public String planejarEntrega(String carga) {
        Transporte transporte = criarTransporte();
        return "[" + getClass().getSimpleName() + " criou "
                + transporte.getClass().getSimpleName() + "]\n"
                + transporte.entregar(carga);
    }
}
