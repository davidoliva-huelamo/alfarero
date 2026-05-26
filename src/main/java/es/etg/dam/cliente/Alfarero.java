package es.etg.dam.cliente;

import es.etg.dam.servidor.Galeria;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Alfarero implements Runnable {

    private final String MSG_ERROR_EXPOSICION = "El alfarero %s no a podido exponer la obra %d";
    
    private final Galeria galeria;
    private String nombre;
    private int numObras;

    @Override
    public void run() {
            for (int i = 1; i <= numObras; i++) {
                try {
                    galeria.exponer(nombre, i);
                } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR_EXPOSICION, nombre, i));
                }
            }
        }

}
