package OOP;

public class Moto extends Veicolo implements Manutenibile{
    
    private int cilindrata;

    public Moto(String marca, int anno, int cilindrata){
        super(marca,anno);
        if(cilindrata <= 0){
            throw new IllegalArgumentException("Cilindrata non valida");
        }
        this.cilindrata = cilindrata;
    }

    public int getCilindrata(){
        return cilindrata;
    }

    @Override
    public String descrivi(){
        return "Moto: " + getMarca() + " - " + getCilindrata() + " cc";
    }

    @Override
    public String descriviManutenzione(){
        return "Moto " + getMarca() + ": controllo catena e pneumatici";
    }
}
