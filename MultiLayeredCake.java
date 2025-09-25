// MultiLayeredCake.java
/**
 * Adiciona $5 e prefixa "Multi-layered " ao nome do bolo.
 */
public class MultiLayeredCake extends CakeDecorator {

    public MultiLayeredCake(Cake cake) {
        super(cake);
    }

    @Override
    public int getCost() {
        return cake.getCost() + 5;
    }

    @Override
    public String getDescription() {
        // prefixo antes do nome do bolo
        return "Multi-layered " + cake.getDescription();
    }
}
