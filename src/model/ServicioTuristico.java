package model;

/**
 * Representa los datos comunes de un servicio turistico.
 */
public class ServicioTuristico {

    private String nombre;
    private double duracionHoras;

    /** Crea un servicio con nombre y duracion. */
    public ServicioTuristico(String nombre, double duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    /** Devuelve el nombre del servicio. */
    public String getNombre() {
        return nombre;
    }

    /** Cambia el nombre del servicio. */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    /** Devuelve la duracion en horas. */
    public double getDuracionHoras() {
        return duracionHoras;
    }

    /** Cambia la duracion y exige un valor positivo y finito. */
    public void setDuracionHoras(double duracionHoras) {
        if (!Double.isFinite(duracionHoras) || duracionHoras <= 0) {
            throw new IllegalArgumentException(
                    "La duracion debe ser mayor que cero.");
        }
        this.duracionHoras = duracionHoras;
    }

    /** Devuelve los datos comunes como texto. */
    @Override
    public String toString() {
        return "Nombre: " + nombre
                + ", Duracion: " + duracionHoras + " horas";
    }    /** Muestra los datos del servicio. */
    public void mostrarInformacion() {
        System.out.println(toString());
    }
}