package decorator;

// Decorator abstrato: É uma Bebida (implements) e TEM uma Bebida (composição)
public abstract class AdicionalDecorator implements Bebida {

    protected final Bebida bebida;

    public AdicionalDecorator(Bebida bebida) {
        this.bebida = bebida;
    }
}
