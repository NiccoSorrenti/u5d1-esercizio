package niccolosorrenti.u5d1_esercizio.entities;

public class PizzaAnanas extends Topping {

    public PizzaAnanas(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getName() {
//        return pizza.getName().replace(")", ", ananas)");
        return "Pizza Ananas (pomodoro, formaggio, prosciutto, ananas)";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 0.79;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 24;
    }
}
