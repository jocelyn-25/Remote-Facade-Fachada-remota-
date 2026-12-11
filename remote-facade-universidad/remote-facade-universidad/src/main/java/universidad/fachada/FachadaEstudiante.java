package universidad.fachada;

import universidad.dto.ContactoDTO;
import universidad.dto.ResumenEstudianteDTO;
import universidad.remoto.ErrorRemoto;

/** Contrato remoto de grano grueso: una operación por necesidad del cliente. */
public interface FachadaEstudiante {
    ResumenEstudianteDTO consultarResumen(String matricula) throws ErrorRemoto;

    ResumenEstudianteDTO actualizarContacto(ContactoDTO contacto) throws ErrorRemoto;
}
