package niccolosorrenti.u5d1_esercizio.entities;

public class PizzaProsciutto extends Topping {

    public PizzaProsciutto(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getName() {
//        return pizza.getName().replace(")", ", prosciutto)");
        return pizza.getName().substring(0, pizza.getName().length() - 1) + ", prosciutto)";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 0.99;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 35;
    }
}
