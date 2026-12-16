package OOP;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Map2 {

    public static void main(String[] args) {

        List<String> vendite = List.of(
                "Computer",
                "Mouse",
                "Tastiera",
                "Computer",
                "Mouse",
                "Computer",
                "Monitor",
                "Tastiera",
                "Computer",
                "Mouse"
        );

        Map<String, Integer> artVenduti = new HashMap<>();

        for (String v : vendite) {
            int venduti = artVenduti.getOrDefault(v, 0);
            artVenduti.put(v, venduti + 1);
        }

        for (Map.Entry<String, Integer> entry : artVenduti.entrySet()) {
            System.out.println("L'articolo : " + entry.getKey() + " è stato venduto " + entry.getValue() + " volte");
        }

        System.out.println("Ci sono " + artVenduti.size() + " prodotti differenti");

        int totaleVendite = 0;

        for (Map.Entry<String, Integer> entry : artVenduti.entrySet()) {
            totaleVendite += entry.getValue();
        }

        System.out.println("Il totale delle vendite è " + totaleVendite);

        int quanitaVenduto = 0;
        String piuVenduto = "";

        for (Map.Entry<String, Integer> entry : artVenduti.entrySet()) {
            if (entry.getValue() > quanitaVenduto) {
                quanitaVenduto = entry.getValue();
            }
            if (entry.getValue() == quanitaVenduto) {
                piuVenduto = entry.getKey();
            }
        }
        System.out.println("Il prodotto più venduto è " + piuVenduto + " con " + quanitaVenduto + " quantità vendute");

        for (Map.Entry<String, Integer> entry : artVenduti.entrySet()) {
            if (entry.getValue() > 2) {
                System.out.println(entry);
            }
        }
    }

}
