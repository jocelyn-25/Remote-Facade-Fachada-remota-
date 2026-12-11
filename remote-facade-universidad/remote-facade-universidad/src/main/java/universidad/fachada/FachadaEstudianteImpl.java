package universidad.fachada;

import universidad.dominio.Estudiante;
import universidad.dominio.RepositorioEstudiantes;
import universidad.dto.ContactoDTO;
import universidad.dto.ResumenEstudianteDTO;
import universidad.remoto.ErrorRemoto;

/**
 * FACHADA REMOTA (lado servidor).
 * No contiene reglas de negocio: busca, delega en el dominio y ensambla DTO.
 */
public class FachadaEstudianteImpl implements FachadaEstudiante {
    private final RepositorioEstudiantes repositorio;

    public FachadaEstudianteImpl(RepositorioEstudiantes repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public ResumenEstudianteDTO consultarResumen(String matricula) throws ErrorRemoto {
        return EnsambladorResumen.ensamblar(buscar(matricula));
    }

    @Override
    public ResumenEstudianteDTO actualizarContacto(ContactoDTO contacto) throws ErrorRemoto {
        Estudiante estudiante = buscar(contacto.matricula());
        try {
            estudiante.actualizarContacto(contacto.correo(), contacto.telefono());
        } catch (IllegalArgumentException error) {
            throw new ErrorRemoto("DATOS_INVALIDOS", error.getMessage());
        }
        return EnsambladorResumen.ensamblar(estudiante);
    }

    private Estudiante buscar(String matricula) throws ErrorRemoto {
        return repositorio.buscar(matricula).orElseThrow(() ->
                new ErrorRemoto("NO_ENCONTRADO", "No existe la matrícula " + matricula + "."));
    }
}
