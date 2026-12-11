package universidad.dominio;

import java.util.ArrayList;
import java.util.List;

/** Entidad del dominio. Aquí viven las reglas de negocio, no en la fachada. */
public class Estudiante {
    private final String matricula;
    private final String nombre;
    private String correo;
    private String telefono;
    private final List<Materia> materias = new ArrayList<>();

    public Estudiante(String matricula, String nombre, String correo, String telefono) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    public void inscribir(Materia materia) { materias.add(materia); }

    /** Cambia ambos datos o ninguno: primero valida y después asigna. */
    public void actualizarContacto(String nuevoCorreo, String nuevoTelefono) {
        if (nuevoCorreo == null || !nuevoCorreo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("El correo no es válido.");
        }
        if (nuevoTelefono == null || !nuevoTelefono.matches("\\d{10}")) {
            throw new IllegalArgumentException("El teléfono debe tener 10 dígitos.");
        }
        correo = nuevoCorreo;
        telefono = nuevoTelefono;
    }

    /** Promedio ponderado por créditos. */
    public double calcularPromedio() {
        int creditos = totalCreditos();
        if (creditos == 0) return 0.0;
        double suma = 0;
        for (Materia m : materias) suma += m.getCalificacion() * m.getCreditos();
        return suma / creditos;
    }

    public int totalCreditos() {
        return materias.stream().mapToInt(Materia::getCreditos).sum();
    }

    public String getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public List<Materia> getMaterias() { return List.copyOf(materias); }
}
