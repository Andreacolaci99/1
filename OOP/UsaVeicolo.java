package OOP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UsaVeicolo {

    public static void main(String[] args) {

        Auto auto = new Auto("Peugeot", 2023, 5);
        Moto moto = new Moto("Yamaha", 2024, 700);
        Camion camion = new Camion("Iveco", 2024, 3500);
        Auto auto2 = new Auto("BMW", 2022, 4);
        Auto auto3 = new Auto("Peugeot", 2021, 5);

        List<Veicolo> veicoli = new ArrayList<>();

        veicoli.add(auto);
        veicoli.add(auto2);
        veicoli.add(auto3);
        veicoli.add(moto);
        veicoli.add(camion);

        Set<String> marcheUniche = new HashSet<>();

        for (Veicolo v : veicoli) {
            marcheUniche.add(v.getMarca());
        }

        for (String m : marcheUniche) {
            System.out.println(m);
        }

        Map<String, Integer> conteggioPerMarca = new HashMap<>();

        for(Veicolo v : veicoli){
            int quantita = conteggioPerMarca.getOrDefault(v.getMarca(), 0);
            conteggioPerMarca.put(v.getMarca(), quantita + 1);
        }

        for (Map.Entry<String, Integer> entry : conteggioPerMarca.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
