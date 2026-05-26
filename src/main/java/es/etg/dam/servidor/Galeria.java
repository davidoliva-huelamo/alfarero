package es.etg.dam.servidor;

public class Galeria {

    private static final int MAX_OBRAS = 1;
    private static final int MIN_OBRAS = 0;

    private int numObras = 0;

    public synchronized void exponer (String nombre, int numObra) throws InterruptedException {
        while (numObras == MAX_OBRAS) {
            wait();
        }
        this.numObras++;
        System.out.println(String.format("Exponiendo %s. Obras en la galería: %d", nombre, numObras));
        notify();
    }

    public synchronized void vender(String nombre, int numObra) throws InterruptedException {
        while (numObras == MIN_OBRAS) {
            wait();
        }
        numObras--;
        System.out.println(String.format("Vendiendo %s. Obras en la galería: %d", nombre, numObras));
        notify();
    }
}
