public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        Cake v1 = new VanillaCake(); // $10
        Cake v2 = new MultiLayeredCake(new VanillaCake()); // $15, "Multi-layered Vanilla cake"
        Cake c1 = new Sprinkles(new ChocolateCake()); // $12, "Chocolate cake with sprinkles"
        Cake c2 = new Saying(new Sprinkles(new MultiLayeredCake(new ChocolateCake())), "Happy B-Day"); // $17
        Cake s1 = new StrawberryCake(); // $20, "Strawberry cake"

        order.addCake(v1);
        order.addCake(v2);
        order.addCake(c1);
        order.addCake(c2);
        order.addCake(s1); // Adicionando o bolo de morango ao pedido

        order.printOrder();
    }
}
