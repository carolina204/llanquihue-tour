package data;

import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import java.util.List;
import java.util.ArrayList;

/**
 * Administra una coleccion polimorfica de servicios.
 */
public class GestorServicios {

    private final List<ServicioTuristico> servicios;

    /** Crea seis servicios de distintos tipos. */
    public GestorServicios() {
        servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica(
                "Sabores del Lago", 3.5, 4));
        servicios.add(new RutaGastronomica(
                "Cocina del Sur", 4.0, 5));

        servicios.add(new PaseoLacustre(
                "Navegando Llanquihue", 2.0, "Catamaran"));
        servicios.add(new PaseoLacustre(
                "Atardecer en el Lago", 1.5, "Lancha"));

        servicios.add(new ExcursionCultural(
                "Historia de Frutillar", 3.0,
                "Museo Colonial Aleman"));
        servicios.add(new ExcursionCultural(
                "Patrimonio de Puerto Varas", 2.5,
                "Iglesia del Sagrado Corazon"));
    }

    /** Devuelve una copia de la lista de servicios. */
    public List<ServicioTuristico> obtenerServicios() {
        return new ArrayList<>(servicios);
    }

    /** Recorre la lista usando referencias de la superclase. */
    public void mostrarServiciosDePrueba() {
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
            System.out.println();
        }
    }
}