package universidad.dto;

import java.io.Serializable;
import java.util.List;

/** Todo lo que necesita la pantalla "Mi resumen" en una sola respuesta. */
public record ResumenEstudianteDTO(
        String matricula, String nombre, String correo, String telefono,
        List<MateriaDTO> materias, int totalCreditos, double promedio) implements Serializable { }
