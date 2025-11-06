package ejercicio3;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

/**
 * Clase que representa un Libro con sus datos básicos.
 * Esta clase es inmutable (todos los campos son final) para evitar errores
 * al trabajar con Streams y programación funcional.
 *
 * Anotaciones Lombok utilizadas:
 * - @Getter: Genera automáticamente los métodos getter para todos los campos
 * - @AllArgsConstructor: Genera un constructor con todos los campos como parámetros
 * - @ToString: Genera automáticamente el método toString()
 */
@Getter
@AllArgsConstructor
@ToString
public class Libro {
    private final String titulo;
    private final String autor;
    private final int paginas;
    private final double precio;
}
