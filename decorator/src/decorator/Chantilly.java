package decorator;

// ConcreteDecorator 3: adiciona Chantilly dinamicamente
public class Chantilly extends AdicionalDecorator {

    public Chantilly(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Chantilly";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 2.50;
    }
}
