package dao;

import modelo.Producto;
import java.sql.*;

public class ProductoDAO {

    public void crearProducto(Producto p) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO PRODUCTO (NOMBRE, PRECIO) VALUES (?, ?)"
        );
        ps.setString(1, p.getNombre());
        ps.setDouble(2, p.getPrecio());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public Producto buscarPorId(int id) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM PRODUCTO WHERE ID = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Producto p = null;
        if(rs.next()) {
            p = new Producto(rs.getInt("ID"), rs.getString("NOMBRE"), rs.getDouble("PRECIO"));
        }
        rs.close();
        ps.close();
        conn.close();
        return p;
    }
}
