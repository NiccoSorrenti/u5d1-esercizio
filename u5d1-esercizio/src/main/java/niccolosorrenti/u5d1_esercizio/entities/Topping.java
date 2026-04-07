package niccolosorrenti.u5d1_esercizio.entities;

public abstract class Topping extends Pizza {

    protected Pizza pizza;

    public Topping(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public int getCalories() {
        return 0;
    }
}
