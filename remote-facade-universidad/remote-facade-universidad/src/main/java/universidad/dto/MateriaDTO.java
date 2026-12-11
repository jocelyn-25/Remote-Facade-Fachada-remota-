package universidad.dto;

import java.io.Serializable;

/** Datos de una materia que viajan por la red. No tiene lógica. */
public record MateriaDTO(String nombre, int creditos, double calificacion) implements Serializable { }
