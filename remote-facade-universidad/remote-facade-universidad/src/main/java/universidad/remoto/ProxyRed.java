package universidad.remoto;

import universidad.dto.ContactoDTO;
import universidad.dto.ResumenEstudianteDTO;
import universidad.fachada.FachadaEstudiante;

import java.io.*;

/**
 * Simula la red sin sockets ni credenciales: cuenta cada viaje, suma una latencia
 * ficticia y serializa los datos para que cliente y servidor no compartan objetos.
 */
public class ProxyRed implements FachadaEstudiante {
    public static final int LATENCIA_MS = 100;

    private final FachadaEstudiante servidor;
    private int llamadas;

    public ProxyRed(FachadaEstudiante servidor) { this.servidor = servidor; }

    @Override
    public ResumenEstudianteDTO consultarResumen(String matricula) throws ErrorRemoto {
        llamadas++;
        return transmitir(servidor.consultarResumen(matricula));
    }

    @Override
    public ResumenEstudianteDTO actualizarContacto(ContactoDTO contacto) throws ErrorRemoto {
        llamadas++;
        return transmitir(servidor.actualizarContacto(transmitir(contacto)));
    }

    public int getLlamadas() { return llamadas; }

    public int getLatenciaAcumulada() { return llamadas * LATENCIA_MS; }

    @SuppressWarnings("unchecked")
    private static <T extends Serializable> T transmitir(T objeto) {
        try {
            var bytes = new ByteArrayOutputStream();
            try (var salida = new ObjectOutputStream(bytes)) {
                salida.writeObject(objeto);
            }
            try (var entrada = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
                return (T) entrada.readObject();
            }
        } catch (IOException | ClassNotFoundException error) {
            throw new IllegalStateException("No se pudo transmitir el objeto.", error);
        }
    }
}
