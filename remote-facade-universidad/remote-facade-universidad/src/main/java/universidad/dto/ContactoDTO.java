package universidad.dto;

import java.io.Serializable;

/** Petición de grano grueso: correo y teléfono se actualizan juntos. */
public record ContactoDTO(String matricula, String correo, String telefono) implements Serializable { }
