// Saying.java
/**
 * Não altera o custo e sufixa " with saying 'X'".
 */
public class Saying extends CakeDecorator {

    private final String text;

    public Saying(Cake cake, String text) {
        super(cake);
        this.text = text;
    }

    @Override
    public int getCost() {
        return cake.getCost(); // sem acréscimo
    }

    @Override
    public String getDescription() {
        return cake.getDescription() + " with saying '" + text + "'";
    }
}
