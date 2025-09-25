public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        // ○ Bolo de chocolate
        Cake chocolateCake = new ChocolateCake();
        order.addCake(chocolateCake);

        // ○ Bolo de baunilha com o dizer "PLAIN!"
        Cake plainVanilla = new Saying(new VanillaCake(), "PLAIN!");
        order.addCake(plainVanilla);

        // ○ Bolo de baunilha com granulado com os dizeres "FANCY"
        Cake fancyVanilla = new Saying(new Sprinkles(new VanillaCake()), "FANCY");
        order.addCake(fancyVanilla);

        // ○ Bolo de morango em várias camadas com granulado duplo e dois dizeres "One of" e "EVERYTHING"
        Cake specialStrawberry = new Saying(
            new Saying(
                new Sprinkles(
                    new Sprinkles(
                        new MultiLayeredCake(new StrawberryCake())
                    )
                ),
                "One of"
            ),
            "EVERYTHING"
        );
        order.addCake(specialStrawberry);

        // Imprime o pedido
        order.printOrder();
    }
}