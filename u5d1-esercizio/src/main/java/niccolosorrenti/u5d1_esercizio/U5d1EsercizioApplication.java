package niccolosorrenti.u5d1_esercizio;

import niccolosorrenti.u5d1_esercizio.entities.Menu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U5d1EsercizioApplication {

    public static void main(String[] args) {
        SpringApplication.run(U5d1EsercizioApplication.class, args);

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U5d1EsercizioApplication.class);

        Menu menu = ctx.getBean(Menu.class);
        menu.printMenu();
    }

}
