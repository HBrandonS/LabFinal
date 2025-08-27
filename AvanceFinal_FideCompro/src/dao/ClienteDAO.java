package dao;

import modelo.Cliente;
import java.sql.*;

public class ClienteDAO {

    public void crearCliente(Cliente c) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO CLIENTE (NOMBRE, CEDULA, TELEFONO) VALUES (?, ?, ?)"
        );
        ps.setString(1, c.getNombre());
        ps.setString(2, c.getCedula());
        ps.setString(3, c.getTelefono());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public Cliente buscarPorId(int id) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM CLIENTE WHERE ID = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Cliente c = null;
        if(rs.next()) {
            c = new Cliente(rs.getString("NOMBRE"), rs.getString("CEDULA"), rs.getString("TELEFONO"));
        }
        rs.close();
        ps.close();
        conn.close();
        return c;
    }
}

