package data;

import model.Registrable;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import java.util.ArrayList;

/**
 * Almacena entidades y genera sus resumenes.
 */
public class GestorEntidades {

    private final ArrayList<Registrable> entidades = new ArrayList<>();

    /** Agrega una entidad a la lista. */
    public void agregar(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException(
                    "La entidad no puede ser nula.");
        }

        entidades.add(entidad);
    }

    /** Genera un resumen con informacion especifica por tipo. */
    public String mostrarRegistros() {
        if (entidades.isEmpty()) {
            return "Todavia no hay registros.";
        }

        StringBuilder resultado = new StringBuilder();

        for (Registrable entidad : entidades) {
            resultado.append(entidad.mostrarResumen()).append("\n");

            if (entidad instanceof RutaGastronomica) {
                RutaGastronomica ruta = (RutaGastronomica) entidad;
                resultado.append("Paradas para coordinar: ")
                        .append(ruta.getNumeroDeParadas());

            } else if (entidad instanceof PaseoLacustre) {
                PaseoLacustre paseo = (PaseoLacustre) entidad;
                resultado.append("Embarcacion que se debe preparar: ")
                        .append(paseo.getTipoEmbarcacion());

            } else if (entidad instanceof ExcursionCultural) {
                ExcursionCultural excursion =
                        (ExcursionCultural) entidad;
                resultado.append("Lugar de la visita cultural: ")
                        .append(excursion.getLugarHistorico());
            }

            resultado.append("\n\n");
        }

        return resultado.toString();
    }
}