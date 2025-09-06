package org.educatiom.data;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class Conexion {

    private static final Logger logger = LoggerFactory.getLogger(Conexion.class);
    private static Conexion instancia;
    private static final String URL = "jdbc:postgresql://localhost:5432/bd_person_la_tec_avanz";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "1234";

    /** Constructor privado para implementar Singleton. */
    private Conexion() {
        try {
            Class.forName("org.postgresql.Driver");
            logger.info("Driver PostgreSQL cargado exitosamente.");
        } catch (ClassNotFoundException e) {
            logger.error("No se pudo cargar el driver PostgreSQL. Asegúrate de que la dependencia esté en el classpath.", e);
            throw new RuntimeException("Fallo al iniciar el driver JDBC", e);
        }
    }

    /**
     * Retorna la instancia única de la clase.
     * @return instancia de Conexion
     */
    public static Conexion getInstance() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    /**
     * Establece y retorna una conexión a la base de datos.
     *
     * @return una nueva conexión activa a la base de datos.
     * @throws SQLException si ocurre un error al intentar establecer la conexión.
     */
    public Connection getConnection() throws SQLException {
        logger.debug("Intentando establecer conexión a la base de datos...");
        Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        logger.debug("Conexión establecida exitosamente.");
        return connection;
    }

    /**
     * Cierra un ResultSet de forma segura.
     * @param resultSet el ResultSet a cerrar.
     */
    public static void closeResultSet(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
                logger.debug("ResultSet cerrado.");
            } catch (SQLException e) {
                logger.error("Error al cerrar ResultSet.", e);
            }
        }
    }

    /**
     * Cierra un Statement (o PreparedStatement) de forma segura.
     * @param statement el Statement a cerrar.
     */
    public static void closeStatement(Statement statement) {
        if (statement != null) {
            try {
                statement.close();
                logger.debug("Statement cerrado.");
            } catch (SQLException e) {
                logger.error("Error al cerrar Statement.", e);
            }
        }
    }

    /**
     * Cierra una conexión de forma segura.
     * @param connection la Connection a cerrar.
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                logger.debug("Conexión cerrada.");
            } catch (SQLException e) {
                logger.error("Error al cerrar Connection.", e);
            }
        }
    }
}