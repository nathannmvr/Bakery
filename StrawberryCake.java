// StrawberryCake.java
public class StrawberryCake extends Cake {
    @Override
    public int getCost() {
        return 2 * super.getCost();  // Custo do bolo de morango é o dobro do custo padrão
    }

    @Override
    public String getDescription() {
        return "Strawberry cake";
    }
}
