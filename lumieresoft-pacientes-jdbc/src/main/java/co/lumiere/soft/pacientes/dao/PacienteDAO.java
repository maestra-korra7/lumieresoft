package co.lumiere.soft.pacientes.dao;

import co.lumiere.soft.pacientes.model.Paciente;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones de base de datos del módulo de pacientes:
 * inserción, consulta, actualización y eliminación (CRUD).
 */
public interface PacienteDAO {

    int insertar(Paciente paciente) throws SQLException;

    List<Paciente> listarTodos() throws SQLException;

    Optional<Paciente> buscarPorId(int idPaciente) throws SQLException;

    Optional<Paciente> buscarPorDocumento(String numeroDocumento) throws SQLException;

    boolean actualizar(Paciente paciente) throws SQLException;

    boolean eliminar(int idPaciente) throws SQLException;
}
