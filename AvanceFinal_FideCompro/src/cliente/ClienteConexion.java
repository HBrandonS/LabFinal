package cliente;

import java.io.*;
import java.net.Socket;

public class ClienteConexion {
    private Socket socket;
    private ObjectOutputStream salida;
    private ObjectInputStream entrada;

    public ClienteConexion() throws IOException {
        // ⚡ IP y puerto deben coincidir con el servidor
        socket = new Socket("localhost", 5000);

        // ⚡ Primero OOS, luego OIS
        salida = new ObjectOutputStream(socket.getOutputStream());
        entrada = new ObjectInputStream(socket.getInputStream());
    }

    public void enviar(Object obj) throws IOException {
        salida.writeObject(obj);
        salida.flush();
    }

    public Object recibir() throws IOException, ClassNotFoundException {
        return entrada.readObject();
    }

    public void cerrar() throws IOException {
        entrada.close();
        salida.close();
        socket.close();
    }
}
