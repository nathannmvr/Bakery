// Sprinkles.java
/**
 * Adiciona $2 e sufixa " with sprinkles" ao nome do bolo.
 */
public class Sprinkles extends CakeDecorator {

    public Sprinkles(Cake cake) {
        super(cake);
    }

    @Override
    public int getCost() {
        return cake.getCost() + 2;
    }

    @Override
    public String getDescription() {
        // sufixo no final
        return cake.getDescription() + " with sprinkles";
    }
}
