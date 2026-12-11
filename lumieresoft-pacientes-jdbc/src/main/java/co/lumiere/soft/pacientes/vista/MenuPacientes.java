package co.lumiere.soft.pacientes.vista;

import co.lumiere.soft.pacientes.dao.PacienteDAO;
import co.lumiere.soft.pacientes.model.Paciente;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Menú de consola del módulo de pacientes. Permite probar las cuatro
 * operaciones del CRUD contra la base de datos.
 */
public class MenuPacientes {

    private static final int OPCION_SALIR = 0;

    private final PacienteDAO pacienteDAO;
    private final Scanner lector;

    public MenuPacientes(PacienteDAO pacienteDAO, Scanner lector) {
        this.pacienteDAO = pacienteDAO;
        this.lector = lector;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarOpciones();
            opcion = leerEntero("Elige una opción: ");
            try {
                ejecutarOpcion(opcion);
            } catch (SQLException e) {
                System.out.println("Error con la base de datos: " + e.getMessage());
            }
        } while (opcion != OPCION_SALIR);
    }

    private void mostrarOpciones() {
        System.out.println();
        System.out.println("=== LumièreSoft · Módulo de pacientes ===");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Listar pacientes");
        System.out.println("3. Buscar paciente por documento");
        System.out.println("4. Actualizar paciente");
        System.out.println("5. Eliminar paciente");
        System.out.println("0. Salir");
    }

    private void ejecutarOpcion(int opcion) throws SQLException {
        switch (opcion) {
            case 1 -> registrarPaciente();
            case 2 -> listarPacientes();
            case 3 -> buscarPaciente();
            case 4 -> actualizarPaciente();
            case 5 -> eliminarPaciente();
            case OPCION_SALIR -> System.out.println("Hasta pronto.");
            default -> System.out.println("Opción no válida.");
        }
    }

    private void registrarPaciente() throws SQLException {
        System.out.println("--- Registrar paciente ---");
        Paciente paciente = leerDatosPaciente(new Paciente());
        int idGenerado = pacienteDAO.insertar(paciente);
        System.out.println("Paciente registrado con el id " + idGenerado + ".");
    }

    private void listarPacientes() throws SQLException {
        List<Paciente> pacientes = pacienteDAO.listarTodos();
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        System.out.println(String.format("%-4s %-12s %-28s %-11s %-7s %s",
                "ID", "Documento", "Nombre", "Teléfono", "Piel", "Alergias"));
        pacientes.forEach(System.out::println);
    }

    private void buscarPaciente() throws SQLException {
        String numeroDocumento = leerTexto("Número de documento: ");
        Optional<Paciente> encontrado = pacienteDAO.buscarPorDocumento(numeroDocumento);
        if (encontrado.isPresent()) {
            mostrarDetalle(encontrado.get());
        } else {
            System.out.println("No se encontró un paciente con ese documento.");
        }
    }

    private void actualizarPaciente() throws SQLException {
        int idPaciente = leerEntero("Id del paciente a actualizar: ");
        Optional<Paciente> encontrado = pacienteDAO.buscarPorId(idPaciente);
        if (encontrado.isEmpty()) {
            System.out.println("No existe un paciente con ese id.");
            return;
        }
        System.out.println("Escribe los nuevos datos:");
        Paciente pacienteEditado = leerDatosPaciente(encontrado.get());
        if (pacienteDAO.actualizar(pacienteEditado)) {
            System.out.println("Paciente actualizado correctamente.");
        }
    }

    private void eliminarPaciente() throws SQLException {
        int idPaciente = leerEntero("Id del paciente a eliminar: ");
        String confirmacion = leerTexto("¿Seguro que deseas eliminarlo? (s/n): ");
        if (!confirmacion.equalsIgnoreCase("s")) {
            System.out.println("Eliminación cancelada.");
            return;
        }
        if (pacienteDAO.eliminar(idPaciente)) {
            System.out.println("Paciente eliminado.");
        } else {
            System.out.println("No existe un paciente con ese id.");
        }
    }

    private Paciente leerDatosPaciente(Paciente paciente) {
        paciente.setNumeroDocumento(leerTexto("Número de documento: "));
        paciente.setNombres(leerTexto("Nombres: "));
        paciente.setApellidos(leerTexto("Apellidos: "));
        paciente.setFechaNacimiento(leerFecha("Fecha de nacimiento (AAAA-MM-DD): "));
        paciente.setTelefono(leerTexto("Teléfono: "));
        paciente.setCorreo(leerTexto("Correo: "));
        paciente.setTipoPiel(leerTexto("Tipo de piel (Seca, Grasa, Mixta, Normal, Sensible): "));
        paciente.setTieneAlergias(leerTexto("¿Tiene alergias? (s/n): ").equalsIgnoreCase("s"));
        return paciente;
    }

    private void mostrarDetalle(Paciente paciente) {
        System.out.println("Id: " + paciente.getIdPaciente());
        System.out.println("Nombre: " + paciente.obtenerNombreCompleto());
        System.out.println("Documento: " + paciente.getNumeroDocumento());
        System.out.println("Edad: " + paciente.calcularEdad() + " años");
        System.out.println("Teléfono: " + paciente.getTelefono());
        System.out.println("Correo: " + paciente.getCorreo());
        System.out.println("Tipo de piel: " + paciente.getTipoPiel());
        System.out.println("Alergias: " + (paciente.isTieneAlergias() ? "Sí" : "No"));
        System.out.println("Puede recibir tratamientos: " + (paciente.puedeRecibirTratamiento() ? "Sí" : "No"));
    }

    private String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = lector.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Debes escribir un número.");
            }
        }
    }

    private LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                return LocalDate.parse(leerTexto(mensaje));
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha no válido. Ejemplo: 1999-08-25");
            }
        }
    }
}
