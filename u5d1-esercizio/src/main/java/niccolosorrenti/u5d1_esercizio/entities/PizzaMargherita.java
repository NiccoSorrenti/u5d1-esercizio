package niccolosorrenti.u5d1_esercizio.entities;

public class PizzaMargherita extends Pizza {

    @Override
    public String getName() {
        return "Pizza Margherita (pomodoro, formaggio)";
    }

    @Override
    public double getPrice() {
        return 4.99;
    }

    @Override
    public int getCalories() {
        return 1100;
    }
}
