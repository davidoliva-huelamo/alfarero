package es.etg.dam.servidor;

import java.lang.System.Logger;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;

import es.etg.dam.exception.ServidorException;
import es.etg.dam.util.LogUtil;

public class Servidor {

    public static final String HOST = "localhost";
    public static final int PUERTO = 8888;

    private static final String FICHERO_LOG = "servidor.log";
    private static final String MSG_PUERTO_ESCUCHA = "Servidor escuchando en el puerto %d";

    public static void main(String[] args) {
        Logger logger = null;
        Galeria galeria = new Galeria();

        try {
            ServerSocket serverSocket = new ServerSocket(PUERTO);
            logger = LogUtil.crearLog(FICHERO_LOG);

            LogUtil.escribirLog(logger, Level.INFO, String.format(MSG_PUERTO_ESCUCHA, PUERTO));

                while (true) {
                    Socket socket = serverSocket.accept();
                    Thread gestionarCliente = new Thread(new GestionarCliente(socket, galeria, logger));
                    gestionarCliente.start();
                }
        }
        catch (Exception e){
            LogUtil.escribirLog(logger, Level.SEVERE, e.getMessage(), e);
            throw new ServidorException(e.getMessage(), e);
        }
    }
    
}
