package model;

/**
 * Representa un paseo turistico por un lago.
 */
public class PaseoLacustre extends ServicioTuristico implements Registrable {

    private String tipoEmbarcacion;

    /** Crea un paseo con sus datos y embarcacion. */
    public PaseoLacustre(String nombre, double duracionHoras,
                         String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    /** Devuelve el tipo de embarcacion. */
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    /** Cambia el tipo de embarcacion. */
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        if (tipoEmbarcacion == null || tipoEmbarcacion.isBlank()) {
            throw new IllegalArgumentException(
                    "El tipo de embarcacion es obligatorio.");
        }
        this.tipoEmbarcacion = tipoEmbarcacion.trim();
    }

    /** Devuelve todos los datos del paseo. */
    @Override
    public String toString() {
        return "Paseo lacustre: " + super.toString()
                + ", Embarcacion: " + tipoEmbarcacion;
    }    /** Muestra la informacion especifica de este servicio. */
    @Override
    public void mostrarInformacion() {
        System.out.println(toString());
    }
    /**
     * Devuelve el resumen del paseo para mostrarlo en pantalla.
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}