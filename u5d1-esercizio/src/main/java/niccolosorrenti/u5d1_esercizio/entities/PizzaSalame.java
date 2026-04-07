package niccolosorrenti.u5d1_esercizio.entities;

public class PizzaSalame extends Topping {

    public PizzaSalame(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getName() {
//        return pizza.getName().replace(")", ", salame)");
        return pizza.getName().substring(0, pizza.getName().length() - 1) + ", salame)";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 0.99;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 86;
    }
}
