package ejercicio3;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Ejercicio 3: Gestión de Libros usando Streams
 *
 * Este ejercicio demuestra:
 * - filter(): para filtrar libros por cantidad de páginas
 * - map(): para extraer solo los títulos
 * - sorted(): para ordenar alfabéticamente
 * - average(): para calcular promedio de páginas
 * - groupingBy(): para agrupar por autor
 * - counting(): para contar elementos de cada grupo
 * - max(): para encontrar el elemento máximo según un criterio
 */
public class EjercicioLibros {

    public static void ejecutar() {
        System.out.println("\n========== EJERCICIO 3: LIBROS ==========");

        // Creación de datos de ejemplo
        List<Libro> libros = Arrays.asList(
            new Libro("Cien años de soledad", "Gabriel García Márquez", 417, 45.99),
            new Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", 368, 42.50),
            new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 863, 55.00),
            new Libro("1984", "George Orwell", 328, 38.00),
            new Libro("Rebelión en la granja", "George Orwell", 144, 25.00),
            new Libro("El principito", "Antoine de Saint-Exupéry", 96, 20.00),
            new Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", 120, 30.00),
            new Libro("Rayuela", "Julio Cortázar", 600, 48.00),
            new Libro("Ficciones", "Jorge Luis Borges", 174, 35.00),
            new Libro("El Aleph", "Jorge Luis Borges", 203, 36.50)
        );

        // 1. Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente
        System.out.println("1. Títulos de libros con más de 300 páginas (ordenados alfabéticamente):");
        List<String> titulosLargos = libros.stream()
                // filter: filtra solo libros con más de 300 páginas
                .filter(libro -> libro.getPaginas() > 300)
                // map: transforma cada Libro en un String (solo el título)
                .map(Libro::getTitulo)
                // sorted: ordena alfabéticamente (orden natural de String)
                .sorted()
                .collect(Collectors.toList());

        titulosLargos.forEach(titulo -> System.out.println("   - " + titulo));

        // 2. Calcular el promedio de páginas de todos los libros
        System.out.println("\n2. Promedio de páginas de todos los libros:");
        // mapToInt: convierte el Stream<Libro> a IntStream extrayendo las páginas
        OptionalDouble promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average();

        if (promedioPaginas.isPresent()) {
            System.out.printf("   Promedio: %.2f páginas%n", promedioPaginas.getAsDouble());
        }

        // 3. Agrupar los libros por autor y contar cuántos libros tiene cada uno
        System.out.println("\n3. Cantidad de libros por autor:");
        // groupingBy con counting(): agrupa por autor y cuenta cuántos hay en cada grupo
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                    Libro::getAutor,           // Criterio de agrupación
                    Collectors.counting()      // Operación downstream: cuenta elementos
                ));

        librosPorAutor.forEach((autor, cantidad) ->
            System.out.println("   " + autor + ": " + cantidad + " libro(s)")
        );

        // 4. Obtener el libro más caro de la lista
        System.out.println("\n4. Libro más caro:");
        // max: encuentra el elemento máximo según el Comparator proporcionado
        Optional<Libro> libroMasCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio));

        // Verificamos si existe (Optional) y lo mostramos
        if (libroMasCaro.isPresent()) {
            Libro libro = libroMasCaro.get();
            System.out.printf("   \"%s\" de %s - $%.2f%n",
                libro.getTitulo(), libro.getAutor(), libro.getPrecio());
        }

        // Extra: También podemos obtener el libro con más páginas
        System.out.println("\n   Extra - Libro con más páginas:");
        Optional<Libro> libroMasLargo = libros.stream()
                .max(Comparator.comparingInt(Libro::getPaginas));

        if (libroMasLargo.isPresent()) {
            Libro libro = libroMasLargo.get();
            System.out.printf("   \"%s\" de %s - %d páginas%n",
                libro.getTitulo(), libro.getAutor(), libro.getPaginas());
        }

        System.out.println("\n" + "=".repeat(50) + "\n");
    }
}
