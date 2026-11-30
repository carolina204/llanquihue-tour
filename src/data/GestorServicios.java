package data;

import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

/**
 * Crea servicios de ejemplo para probar la jerarquia.
 */
public class GestorServicios {

    /**
     * Crea y muestra dos servicios de cada subclase.
     */
    public void mostrarServiciosDePrueba() {
        RutaGastronomica ruta1 = new RutaGastronomica(
                "Sabores del Lago", 3.5, 4);

        RutaGastronomica ruta2 = new RutaGastronomica(
                "Cocina del Sur", 4.0, 5);

        PaseoLacustre paseo1 = new PaseoLacustre(
                "Navegando Llanquihue", 2.0, "Catamaran");

        PaseoLacustre paseo2 = new PaseoLacustre(
                "Atardecer en el Lago", 1.5, "Lancha");

        ExcursionCultural excursion1 = new ExcursionCultural(
                "Historia de Frutillar", 3.0, "Museo Colonial Aleman");

        ExcursionCultural excursion2 = new ExcursionCultural(
                "Patrimonio de Puerto Varas", 2.5,
                "Iglesia del Sagrado Corazon");

        System.out.println("RUTAS GASTRONOMICAS");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\nPASEOS LACUSTRES");
        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println("\nEXCURSIONES CULTURALES");
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}