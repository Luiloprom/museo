package es.etg.dam;

public class Sala {
    private int aforo = 100;

    public Sala(){
    }

    public void incrementar(){
        aforo++;
    }

    public void decrementar(){
        aforo--;
    }

    public int getAforo(){
        return aforo;
    }
}
