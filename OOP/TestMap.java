package OOP;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestMap {

    public static void main(String[] args) {

        List<String> linguaggi = List.of("Java", "Python", "Java", "C++", "Python", "Java", "JavaScript", "Java");

        Map<String, Integer> conteggioLinguaggi = new HashMap<>();

        for (String l : linguaggi) {
            int quantita = conteggioLinguaggi.getOrDefault(l, 0);
            conteggioLinguaggi.put(l, quantita + 1);
        }

        for (String l : conteggioLinguaggi.keySet()) {   // 1. Stampare tutti i nomi dei linguaggi utilizzando keySet().
            System.out.println(l);
        }
        int occorrenze = 0;

        for (int i : conteggioLinguaggi.values()) {      // 2. Calcolare il numero totale delle occorrenze utilizzando values().
            occorrenze += i;
        }
        System.out.println("Numero occorrenze : " + occorrenze);

        for (Map.Entry<String, Integer> entry : conteggioLinguaggi.entrySet()) {     // 3. Stampare ogni linguaggio con la rispettiva quantità utilizzando entrySet().
            System.out.println(entry);
        }
        int piuFrequente = 0;
        String linguaggioFrequente = "";

        for (Map.Entry<String, Integer> entry : conteggioLinguaggi.entrySet()) {     // 4. Individuare il linguaggio più frequente.
            if (entry.getValue() > piuFrequente) {
                piuFrequente = entry.getValue();
                linguaggioFrequente = entry.getKey();
            }
        }
        System.out.println("Il linguaggio più frequente è " + linguaggioFrequente + " con " + piuFrequente + " occorrenze");
        for (Map.Entry<String, Integer> entry : conteggioLinguaggi.entrySet()) {     // 5. Stampare soltanto i linguaggi che compaiono almeno due volte.
            if (entry.getValue() > 1) {
                System.out.println(entry);
            }
        }
    }
}
