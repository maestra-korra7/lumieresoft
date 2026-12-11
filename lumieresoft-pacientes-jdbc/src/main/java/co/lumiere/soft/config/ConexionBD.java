package co.lumiere.soft.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Administra la conexión con la base de datos MySQL de LumièreSoft por medio de JDBC.
 * Los datos de acceso se leen de variables de entorno para no dejar contraseñas
 * escritas en el código ni subirlas al repositorio.
 */
public final class ConexionBD {

    private static final String URL_POR_DEFECTO =
            "jdbc:mysql://localhost:3306/lumieresoft?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Bogota";
    private static final String USUARIO_POR_DEFECTO = "root";
    private static final String CLAVE_POR_DEFECTO = "";

    private ConexionBD() {
        // Clase utilitaria: no se crean objetos de ella.
    }

    /**
     * Abre una nueva conexión con la base de datos.
     *
     * @return conexión activa con MySQL
     * @throws SQLException si no es posible conectarse
     */
    public static Connection obtenerConexion() throws SQLException {
        String url = leerVariable("LUMIERE_DB_URL", URL_POR_DEFECTO);
        String usuario = leerVariable("LUMIERE_DB_USUARIO", USUARIO_POR_DEFECTO);
        String clave = leerVariable("LUMIERE_DB_CLAVE", CLAVE_POR_DEFECTO);
        return DriverManager.getConnection(url, usuario, clave);
    }

    private static String leerVariable(String nombre, String valorPorDefecto) {
        String valor = System.getenv(nombre);
        return (valor == null || valor.isBlank()) ? valorPorDefecto : valor;
    }
}
