package es.etg.dam.servidor;

import java.net.Socket;

import es.etg.dam.common.Conexion;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class GestionarCliente implements Runnable {

    private Socket socket;
    private Galeria galeria;

    @Override
    public void run() {
    }
}