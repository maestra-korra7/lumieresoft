package co.lumiere.soft;

import co.lumiere.soft.pacientes.dao.PacienteDAOImpl;
import co.lumiere.soft.pacientes.vista.MenuPacientes;

import java.util.Scanner;

/**
 * Punto de entrada del módulo de pacientes de LumièreSoft.
 */
public class LumiereSoftApp {

    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            MenuPacientes menuPacientes = new MenuPacientes(new PacienteDAOImpl(), lector);
            menuPacientes.iniciar();
        }
    }
}
