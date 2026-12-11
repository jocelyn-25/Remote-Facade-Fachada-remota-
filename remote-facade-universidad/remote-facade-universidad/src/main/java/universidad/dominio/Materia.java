package universidad.dominio;

/** Objeto de grano fino: cada getter representaría una llamada si se expusiera por red. */
public class Materia {
    private final String nombre;
    private final int creditos;
    private final double calificacion;

    public Materia(String nombre, int creditos, double calificacion) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.calificacion = calificacion;
    }

    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }
    public double getCalificacion() { return calificacion; }
}
