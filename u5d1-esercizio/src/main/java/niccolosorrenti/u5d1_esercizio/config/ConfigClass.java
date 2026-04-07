package niccolosorrenti.u5d1_esercizio.config;

import niccolosorrenti.u5d1_esercizio.entities.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ConfigClass {

    @Bean
    public Pizza margherita() {
        return new PizzaMargherita();
    }

    @Bean
    public Pizza hawaiianPizza() {
        Pizza pizzaBase = new PizzaMargherita();
        Pizza pizzaConProsciutto = new PizzaProsciutto(pizzaBase);
        Pizza pizzaCompleta = new PizzaAnanas(pizzaConProsciutto);

        return pizzaCompleta;
    }

    @Bean
    public Pizza pizzaSalame() {
        Pizza pizzaBase = new PizzaMargherita();
        Pizza pizzaCompleta = new PizzaSalame(pizzaBase);

        return pizzaCompleta;
    }

    @Bean
    public ToppingInfo formaggio() {
        return new ToppingInfo("formaggio", 0.69, 92);
    }

    @Bean
    public ToppingInfo prosciutto() {
        return new ToppingInfo("prosciutto", 0.99, 35);
    }

    @Bean
    public ToppingInfo cipolla() {
        return new ToppingInfo("cipolla", 0.69, 22);
    }

    @Bean
    public ToppingInfo ananas() {
        return new ToppingInfo("ananas", 0.79, 24);
    }

    @Bean
    public ToppingInfo salame() {
        return new ToppingInfo("salame", 0.99, 86);
    }

    @Bean
    public Drink limonata() {
        return new Drink("Limonata (0.33l)", 1.29, 128);
    }

    @Bean
    public Drink acqua() {
        return new Drink("Acqua (0.5l)", 1.29, 0);
    }

    @Bean
    public Drink vino() {
        return new Drink("Vino (0.75l, 13%)", 7.49, 607);
    }

    @Bean
    public Menu menu() {
        return new Menu(
                List.of(margherita(), hawaiianPizza(), pizzaSalame()),
                List.of(formaggio(), prosciutto(), cipolla(), ananas(), salame()),
                List.of(limonata(), acqua(), vino())
        );
    }
}
