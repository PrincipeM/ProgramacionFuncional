package ejercicio1;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Ejercicio 1: Gestión de Alumnos usando Streams
 *
 * Este ejercicio demuestra:
 * - filter(): para filtrar alumnos aprobados
 * - map(): para transformar objetos (extraer nombres)
 * - sorted(): para ordenar elementos
 * - collect(): para recolectar resultados
 * - average(): para calcular promedios
 * - groupingBy(): para agrupar por criterio
 * - limit(): para limitar resultados
 */
public class EjercicioAlumnos {

    public static void ejecutar() {
        System.out.println("\n========== EJERCICIO 1: ALUMNOS ==========");

        // Creación de datos de ejemplo
        List<Alumno> alumnos = Arrays.asList(
            new Alumno("Juan Pérez", 8.5, "3A"),
            new Alumno("María García", 6.0, "3B"),
            new Alumno("Carlos López", 9.0, "3A"),
            new Alumno("Ana Martínez", 5.5, "3B"),
            new Alumno("Pedro Rodríguez", 7.5, "3A"),
            new Alumno("Laura Fernández", 8.0, "3C"),
            new Alumno("Diego González", 4.0, "3B"),
            new Alumno("Sofía Sánchez", 9.5, "3C"),
            new Alumno("Martín Díaz", 7.0, "3A"),
            new Alumno("Valentina Ruiz", 8.8, "3C")
        );

        // 1. Obtener los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados
        System.out.println("1. Nombres de alumnos aprobados (nota >= 7) en mayúsculas y ordenados:");
        List<String> aprobados = alumnos.stream()
                // filter: filtra solo los alumnos cuya nota sea mayor o igual a 7
                .filter(alumno -> alumno.getNota() >= 7)
                // map: transforma cada Alumno en un String (su nombre en mayúsculas)
                .map(alumno -> alumno.getNombre().toUpperCase())
                // sorted: ordena alfabéticamente los nombres
                .sorted()
                // collect: recolecta todos los elementos en una Lista
                .collect(Collectors.toList());

        aprobados.forEach(nombre -> System.out.println("   - " + nombre));

        // 2. Calcular el promedio general de notas
        System.out.println("\n2. Promedio general de notas:");
        // average() devuelve un OptionalDouble porque puede no haber elementos
        OptionalDouble promedioGeneral = alumnos.stream()
                // mapToDouble: convierte el Stream<Alumno> a DoubleStream extrayendo las notas
                .mapToDouble(Alumno::getNota)
                // average: operación terminal que calcula el promedio
                .average();

        // Verificamos si hay valor y lo mostramos
        if (promedioGeneral.isPresent()) {
            System.out.printf("   Promedio: %.2f%n", promedioGeneral.getAsDouble());
        }

        // 3. Agrupar alumnos por curso usando Collectors.groupingBy()
        System.out.println("\n3. Alumnos agrupados por curso:");
        // groupingBy: agrupa elementos según un criterio (en este caso, por curso)
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));

        // Iteramos sobre el mapa para mostrar los resultados
        alumnosPorCurso.forEach((curso, listaAlumnos) -> {
            System.out.println("   Curso " + curso + ":");
            listaAlumnos.forEach(alumno ->
                System.out.println("      - " + alumno.getNombre() + " (nota: " + alumno.getNota() + ")")
            );
        });

        // 4. Obtener los 3 mejores promedios
        System.out.println("\n4. Los 3 alumnos con mejores notas:");
        List<Alumno> tresMejores = alumnos.stream()
                // sorted con Comparator.comparingDouble y reversed() para ordenar de mayor a menor
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                // limit: limita el stream a los primeros 3 elementos
                .limit(3)
                .collect(Collectors.toList());

        tresMejores.forEach(alumno ->
            System.out.println("   - " + alumno.getNombre() + ": " + alumno.getNota())
        );

        System.out.println("\n" + "=".repeat(50) + "\n");
    }
}
