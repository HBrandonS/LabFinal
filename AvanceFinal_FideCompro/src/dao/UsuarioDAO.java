package dao;

import modelo.Usuario;
import java.sql.*;

public class UsuarioDAO {

    public Usuario validarLogin(String usuario, String password) throws SQLException {
        String sql = "SELECT * FROM USUARIO WHERE usuario = ? AND password = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id"),
                        rs.getString("usuario"),
                        rs.getString("password")
                    );
                }
            }
        }
        return null;
    }
}
