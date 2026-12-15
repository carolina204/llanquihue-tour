package ui;

import javax.swing.SwingUtilities;

/**
 * Inicia la interfaz grafica de Llanquihue Tour.
 */
public class Main {

    /** Abre el menu en el hilo de eventos de Swing. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaServicios ventana = new VentanaServicios();
            ventana.iniciar();
        });
    }
}