package OOP;

import java.util.ArrayList;
import java.util.List;

public class UsaVeicolo {

    public static void main(String[] args) {

        Veicolo v1 = new Auto("Peugeot", 2023, 5);
        Veicolo v2 = new Moto("Yamaha", 2024, 700);

        List<Veicolo> veicoli = new ArrayList<>();

        veicoli.add(v1);
        veicoli.add(v2);

        for (Veicolo v : veicoli) {
            System.out.println(v.descrivi());
        }
        System.out.println("Totale numero veicoli : " + veicoli.size());

        Manutenibile m1 = new Auto("Peugeot", 2023, 5);
        Manutenibile m2 = new Moto("Yamaha", 2024, 700);

        System.out.println(m1.descriviManutenzione());
        System.out.println(m2.descriviManutenzione());

        Camion camion = new Camion("Iveco", 2024, 3500);

        camion.descrivi();
    }
}
