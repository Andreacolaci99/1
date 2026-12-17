package MAP;

public class Prodotto {

    private static int contatore = 100;
    private final int id;
    private String nome;
    private double prezzo;
    private int quantita;
    private String categoria;

    public Prodotto(String nome, double prezzo, int quantita, String categoria) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inserito non valido");
        }

        if (prezzo <= 0) {
            throw new IllegalArgumentException("Prezzo inserito non valido");
        }

        if (quantita < 0) {
            throw new IllegalArgumentException("Quantità inserita non valida");
        }
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria inserita non valida");
        }
        contatore++;
        id = contatore;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return " Il prodotto selezionato è " + nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inserito non valido");
        }
        this.nome = nome;
    }

    public double getPrezzo() {
        return prezzo; 
    }

    public void setPrezzo(double prezzo) {
        if (prezzo <= 0) {
            throw new IllegalArgumentException("Prezzo inserito non valido");
        }
        this.prezzo = prezzo;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        if (quantita < 0) {
            throw new IllegalArgumentException("Quantità inserita non valida");
        }
        this.quantita = quantita;
    }

     public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria inserita non valida");
        }
        this.categoria = categoria;
    }

}
