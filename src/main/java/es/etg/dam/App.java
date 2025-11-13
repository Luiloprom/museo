package es.etg.dam;

public class App {
    public static int PERSONAS_ENTRADA = 1000;
    public static int PERSONAS_SALIDA = 1000;

    public static void main(String[] args) throws Exception{
        Sala sala = new Sala();
        
        for (int i = 0; i < PERSONAS_ENTRADA; i++) {
            Thread entrada = new Thread(new Entrada(sala));
            entrada.start();
        }

        for (int i = 0; i < PERSONAS_SALIDA; i++) {
            Thread salida = new Thread(new Salida(sala));
            salida.start();
        }

        Thread.sleep(PERSONAS_ENTRADA + PERSONAS_SALIDA * 1);
        System.out.println(sala.getAforo());


    }
}