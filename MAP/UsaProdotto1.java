package MAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsaProdotto1 {

    public static void main(String[] args) {

        Prodotto computer = new Prodotto("Computer", 800, 5, "Informatica");
        Prodotto notebook = new Prodotto("NoteBook", 1200, 3, "Informatica");
        Prodotto mouse = new Prodotto("Mouse", 25, 12, "Accessori");
        Prodotto tastiera = new Prodotto("Tastiera", 50, 8, "Accessori");
        Prodotto cuffie = new Prodotto("Cuffie", 80, 6, "Audio");

        List<Prodotto> prodotti = new ArrayList<>();

        prodotti.add(computer);
        prodotti.add(notebook);
        prodotti.add(mouse);
        prodotti.add(tastiera);
        prodotti.add(cuffie);

        Map<String, List<Prodotto>> mapProdotti = new HashMap<>();

        for (Prodotto p : prodotti) {
            String categoria = p.getCategoria();
            if (!mapProdotti.keySet().contains(categoria)) {
                mapProdotti.put(categoria, prodotti);
            }

        }
        System.out.println(mapProdotti);
    }
}
