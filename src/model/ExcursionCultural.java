package model;

/**
 * Representa una excursion a un lugar historico.
 */
public class ExcursionCultural extends ServicioTuristico implements Registrable {

    private String lugarHistorico;

    /** Crea una excursion con sus datos y lugar historico. */
    public ExcursionCultural(String nombre, double duracionHoras,
                             String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    /** Devuelve el lugar historico. */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /** Cambia el lugar historico. */
    public void setLugarHistorico(String lugarHistorico) {
        if (lugarHistorico == null || lugarHistorico.isBlank()) {
            throw new IllegalArgumentException(
                    "El lugar historico es obligatorio.");
        }
        this.lugarHistorico = lugarHistorico.trim();
    }

    /** Devuelve todos los datos de la excursion. */
    @Override
    public String toString() {
        return "Excursion cultural: " + super.toString()
                + ", Lugar historico: " + lugarHistorico;
    }    /** Muestra la informacion especifica de este servicio. */
    @Override
    public void mostrarInformacion() {
        System.out.println(toString());
    }
    /**
     * Devuelve el resumen de la excursion.
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}