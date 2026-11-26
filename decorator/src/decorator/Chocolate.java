package decorator;

// ConcreteDecorator 2: adiciona Chocolate dinamicamente
public class Chocolate extends AdicionalDecorator {

    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Chocolate";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 3.00;
    }
}
