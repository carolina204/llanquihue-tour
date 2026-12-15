package model;

/**
 * Representa una ruta gastronomica con varias paradas.
 */
public class RutaGastronomica extends ServicioTuristico implements Registrable {

    private int numeroDeParadas;

    /** Crea una ruta con nombre, duracion y paradas. */
    public RutaGastronomica(String nombre, double duracionHoras,
                            int numeroDeParadas) {
        super(nombre, duracionHoras);
        setNumeroDeParadas(numeroDeParadas);
    }

    /** Devuelve el numero de paradas. */
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    /** Cambia el numero de paradas y exige un valor positivo. */
    public void setNumeroDeParadas(int numeroDeParadas) {
        if (numeroDeParadas <= 0) {
            throw new IllegalArgumentException(
                    "La ruta debe tener al menos una parada.");
        }
        this.numeroDeParadas = numeroDeParadas;
    }

    /** Devuelve todos los datos de la ruta. */
    @Override
    public String toString() {
        return "Ruta gastronomica: " + super.toString()
                + ", Paradas: " + numeroDeParadas;
    }    /** Muestra la informacion especifica de este servicio. */
    @Override
    public void mostrarInformacion() {
        System.out.println(toString());
    }
    /**
     * Devuelve el resumen de la ruta para mostrarlo en pantalla.
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}