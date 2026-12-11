package universidad.remoto;

/** Único tipo de error que cruza la frontera remota. */
public class ErrorRemoto extends Exception {
    private final String codigo;

    public ErrorRemoto(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }

    public String getCodigo() { return codigo; }
}
