package dao;

import java.sql.*;

public class ConexionBD {
    private static final String URL = "jdbc:derby:fidecompro;create=true";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    public static Connection getConexion() throws SQLException {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        inicializarBD(con);
        return con;
    }

    private static void inicializarBD(Connection con) throws SQLException {
        Statement st = con.createStatement();

        // Tabla USUARIO
        try {
            st.executeUpdate(
                "CREATE TABLE USUARIO (" +
                "id INT PRIMARY KEY, " +
                "usuario VARCHAR(50), " +
                "password VARCHAR(50))"
            );
            System.out.println("Tabla USUARIO creada");
        } catch (SQLException e) {
            if (!e.getSQLState().equals("X0Y32")) throw e; // tabla ya existe
        }

        // Insertar usuario admin si no existe
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM USUARIO WHERE usuario='admin'");
        if (rs.next() && rs.getInt(1) == 0) {
            st.executeUpdate("INSERT INTO USUARIO(id, usuario, password) VALUES (1, 'admin', 'admin123')");
            System.out.println("Usuario admin creado");
        }

        // Tablas CLIENTE, PRODUCTO, FACTURA, FACTURADETALLE
        try {
            st.executeUpdate(
                "CREATE TABLE CLIENTE (" +
                "id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "nombre VARCHAR(100), " +
                "cedula VARCHAR(20), " +
                "telefono VARCHAR(20))"
            );
        } catch (SQLException e) { if (!e.getSQLState().equals("X0Y32")) throw e; }

        try {
            st.executeUpdate(
                "CREATE TABLE PRODUCTO (" +
                "id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "nombre VARCHAR(100), " +
                "precio DOUBLE)"
            );
        } catch (SQLException e) { if (!e.getSQLState().equals("X0Y32")) throw e; }

        try {
            st.executeUpdate(
                "CREATE TABLE FACTURA (" +
                "id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "cliente_id INT, " +
                "fecha DATE, " +
                "total DOUBLE, " +
                "FOREIGN KEY (cliente_id) REFERENCES CLIENTE(id))"
            );
        } catch (SQLException e) { if (!e.getSQLState().equals("X0Y32")) throw e; }

        try {
            st.executeUpdate(
                "CREATE TABLE FACTURADETALLE (" +
                "id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "factura_id INT, " +
                "producto_id INT, " +
                "cantidad INT, " +
                "subtotal DOUBLE, " +
                "FOREIGN KEY (factura_id) REFERENCES FACTURA(id), " +
                "FOREIGN KEY (producto_id) REFERENCES PRODUCTO(id))"
            );
        } catch (SQLException e) { if (!e.getSQLState().equals("X0Y32")) throw e; }

        st.close();
    }
}
