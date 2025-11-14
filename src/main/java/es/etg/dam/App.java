package es.etg.dam;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static int PERSONAS_ENTRADA = 10;
    public static int PERSONAS_SALIDA = 15;

    public static void main(String[] args) throws Exception{
        Sala sala = new Sala();
        List<Thread> hilos = new ArrayList<>();
        
        for (int i = 0; i < PERSONAS_ENTRADA; i++) {
            Thread entrada = new Thread(new Entrada(sala));
            hilos.add(entrada);
            entrada.start();
        }

        for (int i = 0; i < PERSONAS_SALIDA; i++) {
            Thread salida = new Thread(new Salida(sala));
            hilos.add(salida);
            salida.start();
        }

        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println(sala.getAforo());


    }
}