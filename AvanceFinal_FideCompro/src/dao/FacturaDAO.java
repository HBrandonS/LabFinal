package dao;

import modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO {

    public void crearFactura(Factura f) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO FACTURA (CLIENTE_ID, FECHA, TOTAL) VALUES (?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS
        );
        ps.setInt(1, f.getCliente().getId());
        ps.setTimestamp(2, new Timestamp(f.getFecha().getTime()));
        ps.setDouble(3, f.getTotal());
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if(rs.next()) {
            f.setId(rs.getInt(1));
        }

        rs.close();
        ps.close();
        conn.close();
    }

    public void crearDetalle(FacturaDetalle fd) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO FACTURADETALLE (FACTURA_ID, PRODUCTO_ID, CANTIDAD, SUBTOTAL) VALUES (?, ?, ?, ?)"
        );
        ps.setInt(1, fd.getFactura().getId());
        ps.setInt(2, fd.getProducto().getId());
        ps.setInt(3, fd.getCantidad());
        ps.setDouble(4, fd.getSubtotal());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<FacturaDetalle> obtenerDetalles(int facturaId) throws SQLException {
        Connection conn = ConexionBD.getConexion();
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM FACTURADETALLE WHERE FACTURA_ID=?"
        );
        ps.setInt(1, facturaId);
        ResultSet rs = ps.executeQuery();

        List<FacturaDetalle> lista = new ArrayList<>();
        while(rs.next()) {
            FacturaDetalle fd = new FacturaDetalle();
            fd.setCantidad(rs.getInt("CANTIDAD"));
            fd.setSubtotal(rs.getDouble("SUBTOTAL"));
            // Puedes agregar Producto y Factura si quieres
            lista.add(fd);
        }

        rs.close();
        ps.close();
        conn.close();
        return lista;
    }
}
