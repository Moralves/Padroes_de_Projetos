package decorator;

// ConcreteComponent: o objeto base que será "embrulhado" pelos decoradores
public class CafeSimples implements Bebida {

    @Override
    public String getDescricao() {
        return "Café Simples";
    }

    @Override
    public double getPreco() {
        return 5.00;
    }
}
