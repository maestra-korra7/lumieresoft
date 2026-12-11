package co.lumiere.soft.pacientes.dao;

import co.lumiere.soft.config.ConexionBD;
import co.lumiere.soft.pacientes.model.Paciente;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementa las operaciones CRUD del módulo de pacientes usando JDBC.
 * Todas las consultas usan PreparedStatement para no concatenar
 * datos del usuario dentro del SQL.
 */
public class PacienteDAOImpl implements PacienteDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO pacientes (numero_documento, nombres, apellidos, fecha_nacimiento, "
            + "telefono, correo, tipo_piel, tiene_alergias) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_LISTAR =
            "SELECT * FROM pacientes ORDER BY apellidos, nombres";
    private static final String SQL_BUSCAR_POR_ID =
            "SELECT * FROM pacientes WHERE id_paciente = ?";
    private static final String SQL_BUSCAR_POR_DOCUMENTO =
            "SELECT * FROM pacientes WHERE numero_documento = ?";
    private static final String SQL_ACTUALIZAR =
            "UPDATE pacientes SET numero_documento = ?, nombres = ?, apellidos = ?, fecha_nacimiento = ?, "
            + "telefono = ?, correo = ?, tipo_piel = ?, tiene_alergias = ? WHERE id_paciente = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM pacientes WHERE id_paciente = ?";

    @Override
    public int insertar(Paciente paciente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR,
                     Statement.RETURN_GENERATED_KEYS)) {

            asignarParametros(sentencia, paciente);
            sentencia.executeUpdate();

            try (ResultSet llaves = sentencia.getGeneratedKeys()) {
                if (llaves.next()) {
                    int idGenerado = llaves.getInt(1);
                    paciente.setIdPaciente(idGenerado);
                    return idGenerado;
                }
            }
            return 0;
        }
    }

    @Override
    public List<Paciente> listarTodos() throws SQLException {
        List<Paciente> pacientes = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                pacientes.add(convertirFila(resultado));
            }
        }
        return pacientes;
    }

    @Override
    public Optional<Paciente> buscarPorId(int idPaciente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_BUSCAR_POR_ID)) {

            sentencia.setInt(1, idPaciente);
            return consultarUno(sentencia);
        }
    }

    @Override
    public Optional<Paciente> buscarPorDocumento(String numeroDocumento) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_BUSCAR_POR_DOCUMENTO)) {

            sentencia.setString(1, numeroDocumento);
            return consultarUno(sentencia);
        }
    }

    @Override
    public boolean actualizar(Paciente paciente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            asignarParametros(sentencia, paciente);
            sentencia.setInt(9, paciente.getIdPaciente());
            return sentencia.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int idPaciente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {

            sentencia.setInt(1, idPaciente);
            return sentencia.executeUpdate() > 0;
        }
    }

    private void asignarParametros(PreparedStatement sentencia, Paciente paciente) throws SQLException {
        sentencia.setString(1, paciente.getNumeroDocumento());
        sentencia.setString(2, paciente.getNombres());
        sentencia.setString(3, paciente.getApellidos());
        sentencia.setDate(4, Date.valueOf(paciente.getFechaNacimiento()));
        sentencia.setString(5, paciente.getTelefono());
        sentencia.setString(6, paciente.getCorreo());
        sentencia.setString(7, paciente.getTipoPiel());
        sentencia.setBoolean(8, paciente.isTieneAlergias());
    }

    private Optional<Paciente> consultarUno(PreparedStatement sentencia) throws SQLException {
        try (ResultSet resultado = sentencia.executeQuery()) {
            if (resultado.next()) {
                return Optional.of(convertirFila(resultado));
            }
            return Optional.empty();
        }
    }

    private Paciente convertirFila(ResultSet resultado) throws SQLException {
        Paciente paciente = new Paciente();
        paciente.setIdPaciente(resultado.getInt("id_paciente"));
        paciente.setNumeroDocumento(resultado.getString("numero_documento"));
        paciente.setNombres(resultado.getString("nombres"));
        paciente.setApellidos(resultado.getString("apellidos"));
        paciente.setFechaNacimiento(resultado.getDate("fecha_nacimiento").toLocalDate());
        paciente.setTelefono(resultado.getString("telefono"));
        paciente.setCorreo(resultado.getString("correo"));
        paciente.setTipoPiel(resultado.getString("tipo_piel"));
        paciente.setTieneAlergias(resultado.getBoolean("tiene_alergias"));
        return paciente;
    }
}
