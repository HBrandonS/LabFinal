package servidor;

public class MainServidor {
    public static void main(String[] args) {
        try {
            Servidor servidor = new Servidor(5000);
            servidor.iniciar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
