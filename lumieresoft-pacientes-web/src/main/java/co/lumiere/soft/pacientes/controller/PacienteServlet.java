package co.lumiere.soft.pacientes.controller;

import co.lumiere.soft.pacientes.dao.PacienteDAO;
import co.lumiere.soft.pacientes.dao.PacienteDAOImpl;
import co.lumiere.soft.pacientes.model.Paciente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Controlador web del módulo de pacientes.
 * GET: listar, buscar, mostrar el formulario de registro o de edición.
 * POST: guardar (insertar o actualizar) y eliminar.
 */
@WebServlet(name = "PacienteServlet", urlPatterns = "/pacientes")
public class PacienteServlet extends HttpServlet {

    private static final String VISTA_LISTA = "/WEB-INF/vistas/pacientes/lista.jsp";
    private static final String VISTA_FORMULARIO = "/WEB-INF/vistas/pacientes/formulario.jsp";
    private static final String VISTA_ERROR = "/WEB-INF/vistas/error.jsp";
    private static final String[] TIPOS_PIEL = {"Normal", "Seca", "Grasa", "Mixta", "Sensible"};

    private final PacienteDAO pacienteDAO = new PacienteDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = obtenerAccion(request, "listar");

        try {
            switch (accion) {
                case "nuevo" -> mostrarFormulario(request, response, new Paciente());
                case "editar" -> mostrarFormularioEdicion(request, response);
                default -> listarPacientes(request, response);
            }
        } catch (SQLException e) {
            mostrarError(request, response, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = obtenerAccion(request, "");

        try {
            switch (accion) {
                case "guardar" -> guardarPaciente(request, response);
                case "eliminar" -> eliminarPaciente(request, response);
                default -> response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida.");
            }
        } catch (SQLException e) {
            mostrarError(request, response, e);
        }
    }

    private void listarPacientes(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        String documentoBuscado = request.getParameter("documento");
        List<Paciente> pacientes = new ArrayList<>();

        if (documentoBuscado != null && !documentoBuscado.isBlank()) {
            pacienteDAO.buscarPorDocumento(documentoBuscado.trim()).ifPresent(pacientes::add);
        } else {
            pacientes = pacienteDAO.listarTodos();
        }

        request.setAttribute("pacientes", pacientes);
        request.getRequestDispatcher(VISTA_LISTA).forward(request, response);
    }

    private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int idPaciente = convertirEntero(request.getParameter("id"));
        Optional<Paciente> encontrado = pacienteDAO.buscarPorId(idPaciente);

        if (encontrado.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/pacientes?mensaje=noEncontrado");
            return;
        }
        mostrarFormulario(request, response, encontrado.get());
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, Paciente paciente)
            throws ServletException, IOException {
        request.setAttribute("paciente", paciente);
        request.setAttribute("tiposPiel", TIPOS_PIEL);
        request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
    }

    private void guardarPaciente(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        Paciente paciente = new Paciente();
        paciente.setIdPaciente(convertirEntero(request.getParameter("idPaciente")));
        List<String> errores = leerFormulario(request, paciente);

        if (!errores.isEmpty()) {
            request.setAttribute("errores", errores);
            mostrarFormulario(request, response, paciente);
            return;
        }

        boolean esNuevo = paciente.getIdPaciente() == 0;
        try {
            if (esNuevo) {
                pacienteDAO.insertar(paciente);
            } else {
                pacienteDAO.actualizar(paciente);
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            errores.add("Ya existe un paciente con el documento " + paciente.getNumeroDocumento() + ".");
            request.setAttribute("errores", errores);
            mostrarFormulario(request, response, paciente);
            return;
        }

        String mensaje = esNuevo ? "creado" : "actualizado";
        response.sendRedirect(request.getContextPath() + "/pacientes?mensaje=" + mensaje);
    }

    private void eliminarPaciente(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int idPaciente = convertirEntero(request.getParameter("idPaciente"));
        boolean fueEliminado = pacienteDAO.eliminar(idPaciente);
        String mensaje = fueEliminado ? "eliminado" : "noEncontrado";
        response.sendRedirect(request.getContextPath() + "/pacientes?mensaje=" + mensaje);
    }

    /**
     * Pasa los datos del formulario al objeto paciente y devuelve la lista de errores encontrados.
     */
    private List<String> leerFormulario(HttpServletRequest request, Paciente paciente) {
        List<String> errores = new ArrayList<>();

        paciente.setNumeroDocumento(leerCampo(request, "numeroDocumento"));
        paciente.setNombres(leerCampo(request, "nombres"));
        paciente.setApellidos(leerCampo(request, "apellidos"));
        paciente.setTelefono(leerCampo(request, "telefono"));
        paciente.setCorreo(leerCampo(request, "correo"));
        paciente.setTipoPiel(leerCampo(request, "tipoPiel"));
        paciente.setTieneAlergias(request.getParameter("tieneAlergias") != null);

        if (paciente.getNumeroDocumento().isEmpty() || paciente.getNombres().isEmpty()
                || paciente.getApellidos().isEmpty() || paciente.getTelefono().isEmpty()
                || paciente.getTipoPiel().isEmpty()) {
            errores.add("Todos los campos son obligatorios.");
        }
        if (!paciente.getNumeroDocumento().matches("\\d{6,20}")) {
            errores.add("El documento solo puede tener números (entre 6 y 20).");
        }
        if (!paciente.getCorreo().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            errores.add("El correo no tiene un formato válido.");
        }

        try {
            LocalDate fechaNacimiento = LocalDate.parse(leerCampo(request, "fechaNacimiento"));
            if (fechaNacimiento.isAfter(LocalDate.now())) {
                errores.add("La fecha de nacimiento no puede ser futura.");
            }
            paciente.setFechaNacimiento(fechaNacimiento);
        } catch (DateTimeParseException e) {
            errores.add("La fecha de nacimiento no es válida.");
        }
        return errores;
    }

    private String leerCampo(HttpServletRequest request, String nombreCampo) {
        String valor = request.getParameter(nombreCampo);
        return valor == null ? "" : valor.trim();
    }

    private String obtenerAccion(HttpServletRequest request, String accionPorDefecto) {
        String accion = request.getParameter("accion");
        return (accion == null || accion.isBlank()) ? accionPorDefecto : accion;
    }

    private int convertirEntero(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response, SQLException e)
            throws ServletException, IOException {
        log("Error de base de datos en el módulo de pacientes", e);
        request.setAttribute("detalleError", e.getMessage());
        request.getRequestDispatcher(VISTA_ERROR).forward(request, response);
    }
}
