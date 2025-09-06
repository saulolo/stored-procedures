package org.educatiom.data;

import org.educatiom.models.Persona;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestorPersonas {

    private Conexion conexion = Conexion.getInstance();

    public List<Persona> listarPersonas() throws SQLException {
        List<Persona> personas = new ArrayList<>();
        String sql = "{call listarpersonas()}";

        try (Connection conn = conexion.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            while (rs.next()) {
                personas.add(new Persona(
                        rs.getInt("id"),
                        rs.getString("usuario"),
                        rs.getString("contrasena")
                ));
            }
        }
        return personas;
    }

    public void insertarPersona(Persona persona) throws SQLException {

        Connection connection = null;
        PreparedStatement statement = null;


        // Construir la sentencia CALL con los valores directamente en la cadena SQL
        String sql = "CALL insertarPersonas(?, ?, ?)";
        try {
            connection = conexion.getConnection();
            statement = connection.prepareStatement(sql);

            statement.setInt(1, persona.getId());
            statement.setString(2, persona.getUsuario());
            statement.setString(3, persona.getContrasena());
            statement.execute();

        }  finally {
            // Cerrar los recursos de forma segura
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }
}