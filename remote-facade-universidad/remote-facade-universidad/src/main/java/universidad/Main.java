package universidad;

import universidad.cliente.AplicacionMovil;
import universidad.dominio.RepositorioEstudiantes;
import universidad.fachada.FachadaEstudianteImpl;
import universidad.remoto.ProxyRed;

public class Main {
    public static void main(String[] args) {
        var red = new ProxyRed(new FachadaEstudianteImpl(RepositorioEstudiantes.conDatosDeEjemplo()));
        var aplicacion = new AplicacionMovil(red);

        System.out.println("--- 1. Consulta correcta ---");
        System.out.println(aplicacion.mostrarResumen("A001"));

        System.out.println("\n--- 2. Actualización de contacto ---");
        System.out.println(aplicacion.cambiarContacto("A001", "ana.lopez@uni.edu.mx", "7717654321"));

        System.out.println("\n--- 3. Errores controlados ---");
        System.out.println(aplicacion.mostrarResumen("X999"));
        System.out.println(aplicacion.cambiarContacto("A001", "correo-malo", "7710000000"));

        System.out.println("\nViajes por la red: " + red.getLlamadas()
                + " | Latencia simulada: " + red.getLatenciaAcumulada() + " ms");
    }
}
