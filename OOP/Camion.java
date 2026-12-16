package OOP;

public class Camion extends Veicolo implements Manutenibile {

    private int capacitaCaricoKg;

    public Camion(String marca, int anno, int capacitaCaricoKg) {
        super(marca, anno);
        if (capacitaCaricoKg <= 0) {
            throw new IllegalArgumentException("Capacità di carico inserita non corretta");
        }
        this.capacitaCaricoKg = capacitaCaricoKg;
    }

    public int getCapacitaCaricoKg() {
        return capacitaCaricoKg;
    }

    @Override
    public String descrivi() {
        return "Camion: " + getMarca() + " - capacità " + getCapacitaCaricoKg() + " kg";
    }

    @Override
    public String descriviManutenzione() {
        return "Camion: " + getMarca() + " controllo freni e carico";
    }
}
