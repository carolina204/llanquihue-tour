package ui;

import data.GestorServicios;

/**
 * Ejecuta las pruebas de la semana 6.
 */
public class Main {

    /** Muestra los seis servicios turisticos. */
    public static void main(String[] args) {
        System.out.println("SERVICIOS DE LLANQUIHUE TOUR\n");

        GestorServicios gestor = new GestorServicios();
        gestor.mostrarServiciosDePrueba();
    }
}