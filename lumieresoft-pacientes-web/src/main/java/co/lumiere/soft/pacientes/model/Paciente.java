package co.lumiere.soft.pacientes.model;

import java.time.LocalDate;
import java.time.Period;

/**
 * Representa a un paciente atendido en Lumière Derma.
 * Corresponde a la clase Paciente del diagrama de clases del proyecto.
 */
public class Paciente {

    private static final int EDAD_MINIMA_TRATAMIENTO = 14;

    private int idPaciente;
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String correo;
    private String tipoPiel;
    private boolean tieneAlergias;

    public Paciente() {
    }

    public Paciente(String numeroDocumento, String nombres, String apellidos, LocalDate fechaNacimiento,
                    String telefono, String correo, String tipoPiel, boolean tieneAlergias) {
        this.numeroDocumento = numeroDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.correo = correo;
        this.tipoPiel = tipoPiel;
        this.tieneAlergias = tieneAlergias;
    }

    /**
     * Calcula la edad actual del paciente a partir de su fecha de nacimiento.
     *
     * @return edad en años
     */
    public int calcularEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    /**
     * Indica si el paciente tiene la edad mínima para recibir tratamientos.
     *
     * @return true si cumple la edad mínima
     */
    public boolean puedeRecibirTratamiento() {
        return calcularEdad() >= EDAD_MINIMA_TRATAMIENTO;
    }

    public String obtenerNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTipoPiel() {
        return tipoPiel;
    }

    public void setTipoPiel(String tipoPiel) {
        this.tipoPiel = tipoPiel;
    }

    public boolean isTieneAlergias() {
        return tieneAlergias;
    }

    public void setTieneAlergias(boolean tieneAlergias) {
        this.tieneAlergias = tieneAlergias;
    }

    @Override
    public String toString() {
        return String.format("%-4d %-12s %-28s %-11s %-7s %s",
                idPaciente, numeroDocumento, obtenerNombreCompleto(), telefono, tipoPiel,
                tieneAlergias ? "Sí" : "No");
    }
}
