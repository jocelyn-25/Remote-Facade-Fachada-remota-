package universidad.dominio;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Almacén en memoria con los datos de ejemplo. */
public class RepositorioEstudiantes {
    private final Map<String, Estudiante> datos = new HashMap<>();

    public void guardar(Estudiante estudiante) { datos.put(estudiante.getMatricula(), estudiante); }

    public Optional<Estudiante> buscar(String matricula) {
        return Optional.ofNullable(datos.get(matricula));
    }

    public static RepositorioEstudiantes conDatosDeEjemplo() {
        RepositorioEstudiantes repositorio = new RepositorioEstudiantes();
        Estudiante ana = new Estudiante("A001", "Ana López", "ana@uni.edu.mx", "7711234567");
        ana.inscribir(new Materia("Patrones de diseño", 8, 9.5));
        ana.inscribir(new Materia("Bases de datos", 6, 8.5));
        ana.inscribir(new Materia("Redes", 6, 9.0));
        repositorio.guardar(ana);
        return repositorio;
    }
}
