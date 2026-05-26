package es.etg.dam.cliente;

import es.etg.dam.servidor.Galeria;

public class Vendedor implements Runnable {

    private final String MSG_ERROR_VENDEDOR = "El vendedor %s no a podido vender la obra %d";
    
    private final Galeria galeria;
    private String nombre;
    private int numObras;

    @Override
    public void run() {
            for (int i = 1; i <= numObras; i++) {
                try {
                    galeria.vender(nombre, i);
                } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR_VENDEDOR, nombre, i));
                }
            }
        }
}
