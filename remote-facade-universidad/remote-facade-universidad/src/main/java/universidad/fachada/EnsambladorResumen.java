package universidad.fachada;

import universidad.dominio.Estudiante;
import universidad.dto.MateriaDTO;
import universidad.dto.ResumenEstudianteDTO;

/** Traduce objetos del dominio a DTO. */
final class EnsambladorResumen {
    private EnsambladorResumen() { }

    static ResumenEstudianteDTO ensamblar(Estudiante e) {
        var materias = e.getMaterias().stream()
                .map(m -> new MateriaDTO(m.getNombre(), m.getCreditos(), m.getCalificacion()))
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
        return new ResumenEstudianteDTO(e.getMatricula(), e.getNombre(), e.getCorreo(),
                e.getTelefono(), materias, e.totalCreditos(), e.calcularPromedio());
    }
}
