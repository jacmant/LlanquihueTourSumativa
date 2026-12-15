package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.*;

// Clase principal: el menú con ventanas.
public class Main {

    private static final GestorEntidades gestor = new GestorEntidades();

    public static void main(String[] args) {
        gestor.cargarEjemplos();
        String[] opciones = {"Nuevo guía", "Nuevo vehículo", "Nuevo colaborador", "Ver registros", "Salir"};
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
            try {
                if (opcion == 0) {
                    ingresarGuia();
                } else if (opcion == 1) {
                    ingresarVehiculo();
                } else if (opcion == 2) {
                    ingresarColaborador();
                } else if (opcion == 3) {
                    String listado = gestor.generarListado();
                    System.out.println(listado);
                    JOptionPane.showMessageDialog(null, listado);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debes escribir un número válido.");
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            // Cerrar la ventana con la X devuelve -1
        } while (opcion != 4 && opcion != JOptionPane.CLOSED_OPTION);
    }

    // Pide un texto y no acepta vacíos ni "Cancelar"
    private static String pedir(String mensaje) {
        String dato = JOptionPane.showInputDialog(null, mensaje);
        if (dato == null || dato.isBlank()) {
            throw new IllegalArgumentException("Ingreso cancelado: faltan datos.");
        }
        return dato.trim();
    }

    private static int pedirNumero(String mensaje) {
        int numero = Integer.parseInt(pedir(mensaje));
        if (numero <= 0) {
            throw new IllegalArgumentException("El número debe ser mayor que cero.");
        }
        return numero;
    }

    private static Direccion pedirDireccion() {
        return new Direccion(pedir("Calle y número:"), pedir("Ciudad:"), pedir("Región:"));
    }

    private static void ingresarGuia() {
        guardar(new GuiaTuristico(pedir("Nombre:"), pedir("RUT (12345678-5):"), pedirNumero("Edad:"),
                pedirDireccion(), pedir("Idioma:"), pedirNumero("Tarifa por hora:")));
    }

    private static void ingresarVehiculo() {
        guardar(new Vehiculo(pedir("Patente:"), pedir("Tipo (van, minibús...):"), pedirNumero("Capacidad:")));
    }

    private static void ingresarColaborador() {
        guardar(new ColaboradorExterno(pedir("Nombre:"), pedir("RUT (12345678-5):"), pedirNumero("Edad:"),
                pedirDireccion(), pedir("Empresa:"), pedir("Servicio que presta:")));
    }

    private static void guardar(Registrable entidad) {
        gestor.agregar(entidad);
        JOptionPane.showMessageDialog(null, "Registrado:\n" + entidad.mostrarResumen());
    }
}