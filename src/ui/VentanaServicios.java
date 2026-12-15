package ui;

import data.GestorEntidades;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Permite registrar y visualizar servicios mediante ventanas.
 */
public class VentanaServicios {

    private final GestorEntidades gestor = new GestorEntidades();

    /** Muestra el menu principal. */
    public void iniciar() {
        String[] opciones = {
                "Registrar ruta gastronomica",
                "Registrar paseo lacustre",
                "Registrar excursion cultural",
                "Mostrar registros",
                "Salir"
        };

        while (true) {
            int opcion = JOptionPane.showOptionDialog(
                    null,
                    "Selecciona una accion:",
                    "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            if (opcion == -1 || opcion == 4) {
                return;
            }

            try {
                switch (opcion) {
                    case 0:
                        registrarRuta();
                        break;
                    case 1:
                        registrarPaseo();
                        break;
                    case 2:
                        registrarExcursion();
                        break;
                    case 3:
                        mostrarRegistros();
                        break;
                    default:
                        break;
                }
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Revisa los datos: " + e.getMessage(),
                        "Dato incorrecto",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /** Solicita los datos de una ruta gastronomica. */
    private void registrarRuta() {
        String nombre = pedirTexto("Nombre de la ruta:");
        if (nombre == null) {
            return;
        }

        String horas = pedirTexto("Duracion en horas, por ejemplo 2.5:");
        if (horas == null) {
            return;
        }

        String paradas = pedirTexto("Numero de paradas:");
        if (paradas == null) {
            return;
        }

        RutaGastronomica ruta = new RutaGastronomica(
                nombre,
                convertirHoras(horas),
                Integer.parseInt(paradas));

        gestor.agregar(ruta);
        confirmarRegistro();
    }

    /** Solicita los datos de un paseo lacustre. */
    private void registrarPaseo() {
        String nombre = pedirTexto("Nombre del paseo:");
        if (nombre == null) {
            return;
        }

        String horas = pedirTexto("Duracion en horas, por ejemplo 1.5:");
        if (horas == null) {
            return;
        }

        String embarcacion = pedirTexto("Tipo de embarcacion:");
        if (embarcacion == null) {
            return;
        }

        PaseoLacustre paseo = new PaseoLacustre(
                nombre, convertirHoras(horas), embarcacion);

        gestor.agregar(paseo);
        confirmarRegistro();
    }

    /** Solicita los datos de una excursion cultural. */
    private void registrarExcursion() {
        String nombre = pedirTexto("Nombre de la excursion:");
        if (nombre == null) {
            return;
        }

        String horas = pedirTexto("Duracion en horas:");
        if (horas == null) {
            return;
        }

        String lugar = pedirTexto("Lugar historico:");
        if (lugar == null) {
            return;
        }

        ExcursionCultural excursion = new ExcursionCultural(
                nombre, convertirHoras(horas), lugar);

        gestor.agregar(excursion);
        confirmarRegistro();
    }

    /** Solicita texto y permite cancelar el ingreso. */
    private String pedirTexto(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);

        if (texto == null) {
            return null;
        }

        if (texto.isBlank()) {
            throw new IllegalArgumentException(
                    "Los campos son obligatorios.");
        }

        return texto.trim();
    }

    /** Convierte horas permitiendo punto o coma decimal. */
    private double convertirHoras(String texto) {
        return Double.parseDouble(texto.replace(',', '.'));
    }

    /** Confirma que la entidad se agrego correctamente. */
    private void confirmarRegistro() {
        JOptionPane.showMessageDialog(
                null, "Servicio registrado correctamente.");
    }

    /** Muestra los resumenes en una ventana con desplazamiento. */
    private void mostrarRegistros() {
        JTextArea texto = new JTextArea(
                gestor.mostrarRegistros(), 18, 65);
        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setCaretPosition(0);

        JOptionPane.showMessageDialog(
                null,
                new JScrollPane(texto),
                "Servicios registrados",
                JOptionPane.INFORMATION_MESSAGE);
    }
}