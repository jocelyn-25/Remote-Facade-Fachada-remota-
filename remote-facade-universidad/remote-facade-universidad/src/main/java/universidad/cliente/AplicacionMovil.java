package universidad.cliente;

import universidad.dto.ContactoDTO;
import universidad.dto.MateriaDTO;
import universidad.dto.ResumenEstudianteDTO;
import universidad.fachada.FachadaEstudiante;
import universidad.remoto.ErrorRemoto;

/** Cliente: solo conoce la interfaz remota y los DTO, nunca el dominio. */
public class AplicacionMovil {
    private final FachadaEstudiante fachada;

    public AplicacionMovil(FachadaEstudiante fachada) { this.fachada = fachada; }

    public String mostrarResumen(String matricula) {
        try {
            return formatear(fachada.consultarResumen(matricula));
        } catch (ErrorRemoto error) {
            return "Error controlado [" + error.getCodigo() + "]: " + error.getMessage();
        }
    }

    public String cambiarContacto(String matricula, String correo, String telefono) {
        try {
            return formatear(fachada.actualizarContacto(new ContactoDTO(matricula, correo, telefono)));
        } catch (ErrorRemoto error) {
            return "Error controlado [" + error.getCodigo() + "]: " + error.getMessage();
        }
    }

    private String formatear(ResumenEstudianteDTO r) {
        var texto = new StringBuilder();
        texto.append(r.matricula()).append(" - ").append(r.nombre()).append('\n');
        texto.append("Contacto: ").append(r.correo()).append(" | ").append(r.telefono()).append('\n');
        for (MateriaDTO m : r.materias()) {
            texto.append("  * ").append(m.nombre()).append(" (").append(m.creditos())
                 .append(" créditos): ").append(m.calificacion()).append('\n');
        }
        texto.append("Créditos: ").append(r.totalCreditos())
             .append(" | Promedio: ").append(String.format("%.2f", r.promedio()));
        return texto.toString();
    }
}
