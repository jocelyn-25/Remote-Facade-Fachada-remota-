package universidad;

import universidad.dominio.RepositorioEstudiantes;
import universidad.dto.ContactoDTO;
import universidad.fachada.FachadaEstudianteImpl;
import universidad.remoto.ErrorRemoto;
import universidad.remoto.ProxyRed;

/** Pruebas automatizadas sin librerías externas. Termina con código 1 si algo falla. */
public class PruebasFachada {
    private static int fallas = 0;
    private static int total = 0;

    public static void main(String[] args) throws Exception {
        var red = nuevaRed();
        var resumen = red.consultarResumen("A001");
        verificar("El resumen llega en un solo viaje", red.getLlamadas() == 1);
        verificar("Incluye las tres materias", resumen.materias().size() == 3);
        verificar("Suma 20 créditos", resumen.totalCreditos() == 20);
        verificar("Promedio ponderado 9.05", Math.abs(resumen.promedio() - 9.05) < 0.001);

        var nuevo = red.actualizarContacto(new ContactoDTO("A001", "nuevo@uni.edu.mx", "7710000000"));
        verificar("Actualiza correo y teléfono juntos",
                nuevo.correo().equals("nuevo@uni.edu.mx") && nuevo.telefono().equals("7710000000"));

        verificar("Matrícula inexistente",
                codigoDe(() -> red.consultarResumen("X999")).equals("NO_ENCONTRADO"));
        verificar("Teléfono inválido",
                codigoDe(() -> red.actualizarContacto(new ContactoDTO("A001", "otro@uni.edu.mx", "123")))
                        .equals("DATOS_INVALIDOS"));
        verificar("No hay actualización parcial",
                red.consultarResumen("A001").correo().equals("nuevo@uni.edu.mx"));
        verificar("El error también cuenta como viaje", red.getLlamadas() == 5);

        System.out.println("\n" + (total - fallas) + "/" + total + " pruebas correctas");
        if (fallas > 0) System.exit(1);
    }

    private interface Accion { void ejecutar() throws ErrorRemoto; }

    private static String codigoDe(Accion accion) {
        try {
            accion.ejecutar();
            return "SIN_ERROR";
        } catch (ErrorRemoto error) {
            return error.getCodigo();
        }
    }

    private static ProxyRed nuevaRed() {
        return new ProxyRed(new FachadaEstudianteImpl(RepositorioEstudiantes.conDatosDeEjemplo()));
    }

    private static void verificar(String nombre, boolean condicion) {
        total++;
        if (!condicion) fallas++;
        System.out.println((condicion ? "[OK]    " : "[FALLA] ") + nombre);
    }
}
