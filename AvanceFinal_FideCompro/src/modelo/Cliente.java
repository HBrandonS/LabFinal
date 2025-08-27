package modelo;

public class Cliente extends Persona {
    private int id;       // <-- agregar
    private String telefono;

    public Cliente() {}

    public Cliente(String nombre, String cedula, String telefono) {
        super(nombre, cedula);
        this.telefono = telefono;
    }

    // GETTERS Y SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
