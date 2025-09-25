/**
 * Base decorator que envolve um Cake.
 */
public abstract class CakeDecorator extends Cake {
    protected final Cake cake;

    protected CakeDecorator(Cake cake) {
        this.cake = cake;
    }
}
