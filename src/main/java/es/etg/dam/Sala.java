package es.etg.dam;

public class Sala {
    private int aforo = 100;
    
    public synchronized void incrementar(){
        aforo++;
    }

    public synchronized void decrementar(){
        aforo--;
    }

    public int getAforo(){
        return aforo;
    }
}
