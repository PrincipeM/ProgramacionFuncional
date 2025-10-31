package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        import java.util.*;
import java.util.stream.Collectors;
import java.util.Comparator;

/**
 * Resolución del Trabajo Práctico de Programación Funcional (Programación III - UTN).
 * Utiliza Streams de Java para procesar colecciones de forma declarativa.
 */
        public class ResolucionTP {

            // --- 1. DEFINICIÓN DE LAS CLASES (usando Records para inmutabilidad) ---

            record Alumno(String nombre, double nota, String curso) {}
            record Producto(String nombre, String categoria, double precio, int stock) {}
            record Libro(String titulo, String autor, int paginas, double precio) {}
            record Empleado(String nombre, String departamento, double salario, int edad) {}

            // --- MÉTODO PRINCIPAL DONDE SE EJECUTAN LAS SOLUCIONES ---

            public static void main(String[] args) {

                // --- CASO PRÁCTICO 1: ALUMNO ---
                System.out.println("--- Caso Práctico 1: Alumno ---");
                List<Alumno> alumnos = Arrays.asList(
                        new Alumno("Ana", 9.5, "Java"),
                        new Alumno("Luis", 6.0, "Web"),
                        new Alumno("Pedro", 8.0, "Java"),
                        new Alumno("Maria", 5.5, "DB"),
                        new Alumno("Juan", 7.5, "Web"),
                        new Alumno("Carlos", 4.2, "Java"),
                        new Alumno("Eva", 10.0, "Java")
                );

                // 1.1. Nombres de alumnos aprobados (>= 7) en mayúsculas y ordenados.
                System.out.println("\n1.1 Nombres de aprobados (>= 7), mayúsculas y ordenados:");
                List<String> aprobados = alumnos.stream()
                        .filter(a -> a.nota() >= 7)                // Filtra aprobados
                        .map(a -> a.nombre().toUpperCase())     // Convierte nombre a mayúsculas
                        .sorted()                               // Ordena alfabéticamente
                        .collect(Collectors.toList());          // Recolecta en una lista
                System.out.println(aprobados);

                // 1.2. Promedio general de notas.
                System.out.println("\n1.2 Promedio general de notas:");
                double promedioGeneral = alumnos.stream()
                        .mapToDouble(Alumno::nota)              // Mapea a un stream de doubles
                        .average()                              // Calcula el promedio
                        .orElse(0.0);                           // Valor por defecto si la lista está vacía
                System.out.println(String.format("%.2f", promedioGeneral));

                // 1.3. Agrupar alumnos por curso.
                System.out.println("\n1.3 Alumnos agrupados por curso:");
                Map<String, List<Alumno>> porCurso = alumnos.stream()
                        .collect(Collectors.groupingBy(Alumno::curso)); // Agrupa por el atributo 'curso'
                System.out.println(porCurso);

                // 1.4. Obtener los 3 mejores promedios (notas).
                System.out.println("\n1.4 Los 3 mejores promedios (notas):");
                List<Double> mejoresNotas = alumnos.stream()
                        .map(Alumno::nota)                      // Obtiene solo las notas
                        .sorted(Comparator.reverseOrder())      // Ordena de mayor a menor
                        .limit(3)                               // Toma los 3 primeros
                        .collect(Collectors.toList());
                System.out.println(mejoresNotas);

                // --- CASO PRÁCTICO 2: PRODUCTO ---
                System.out.println("\n\n--- Caso Práctico 2: Producto ---");
                List<Producto> productos = Arrays.asList(
                        new Producto("Monitor", "Tecnología", 250.0, 10),
                        new Producto("Teclado", "Tecnología", 80.0, 20),
                        new Producto("Silla", "Oficina", 150.0, 5),
                        new Producto("Mouse", "Tecnología", 40.0, 30),
                        new Producto("Mesa", "Oficina", 120.0, 3),
                        new Producto("Impresora", "Tecnología", 300.0, 8)
                );

                // 2.1. Productos con precio > 100, ordenados por precio descendente.
                System.out.println("\n2.1 Productos con precio > 100 (ordenados desc):");
                List<Producto> caros = productos.stream()
                        .filter(p -> p.precio() > 100)
                        .sorted(Comparator.comparing(Producto::precio).reversed()) // Ordena por precio desc
                        .collect(Collectors.toList());
                System.out.println(caros);

                // 2.2. Agrupar productos por categoría y calcular el stock total.
                System.out.println("\n2.2 Stock total por categoría:");
                Map<String, Integer> stockPorCategoria = productos.stream()
                        .collect(Collectors.groupingBy(
                                Producto::categoria,                        // Agrupa por categoría
                                Collectors.summingInt(Producto::stock)      // Suma el stock de cada grupo
                        ));
                System.out.println(stockPorCategoria);

                // 2.3. String con "nombre:precio" separado por ";".
                System.out.println("\n2.3 String de productos (nombre:precio):");
                String productosString = productos.stream()
                        .map(p -> p.nombre() + ":" + String.format("%.2f", p.precio())) // Mapea a "nombre:precio"
                        .collect(Collectors.joining("; "));         // Une los strings con "; "
                System.out.println(productosString);

                // 2.4. Precio promedio general y por categoría.
                System.out.println("\n2.4 Precio promedio general:");
                double promPrecioGeneral = productos.stream()
                        .mapToDouble(Producto::precio)
                        .average()
                        .orElse(0.0);
                System.out.println(String.format("%.2f", promPrecioGeneral));

                System.out.println("\n2.5 Precio promedio por categoría:");
                Map<String, Double> promPorCategoria = productos.stream()
                        .collect(Collectors.groupingBy(
                                Producto::categoria,
                                Collectors.averagingDouble(Producto::precio) // Calcula el promedio por grupo
                        ));
                System.out.println(promPorCategoria);

                // --- CASO PRÁCTICO 3: LIBRO ---
                System.out.println("\n\n--- Caso Práctico 3: Libro ---");
                List<Libro> libros = Arrays.asList(
                        new Libro("El Aleph", "Borges", 150, 20.0),
                        new Libro("Cien Años de Soledad", "García Márquez", 450, 30.0),
                        new Libro("Ficciones", "Borges", 200, 22.0),
                        new Libro("Rayuela", "Cortázar", 500, 35.0),
                        new Libro("La Casa de los Espíritus", "Allende", 490, 28.0)
                );

                // 3.1. Títulos de libros con > 300 páginas, ordenados alfabéticamente.
                System.out.println("\n3.1 Títulos de libros con más de 300 páginas (ordenados):");
                List<String> titulosLargos = libros.stream()
                        .filter(l -> l.paginas() > 300)
                        .map(Libro::titulo)
                        .sorted()
                        .collect(Collectors.toList());
                System.out.println(titulosLargos);

                // 3.2. Promedio de páginas de todos los libros.
                System.out.println("\n3.2 Promedio de páginas:");
                double promPaginas = libros.stream()
                        .mapToInt(Libro::paginas)
                        .average()
                        .orElse(0.0);
                System.out.println(String.format("%.2f", promPaginas));

                // 3.3. Agrupar libros por autor y contar cuántos tiene cada uno.
                System.out.println("\n3.3 Conteo de libros por autor:");
                Map<String, Long> librosPorAutor = libros.stream()
                        .collect(Collectors.groupingBy(
                                Libro::autor,
                                Collectors.counting() // Cuenta los elementos en cada grupo
                        ));
                System.out.println(librosPorAutor);

                // 3.4. Obtener el libro más caro.
                System.out.println("\n3.4 Libro más caro:");
                Optional<Libro> libroMasCaro = libros.stream()
                        .collect(Collectors.maxBy(Comparator.comparing(Libro::precio))); // Busca el máximo
                // .max(Comparator.comparing(Libro::precio)); // Alternativa
                libroMasCaro.ifPresent(System.out::println);

                // --- CASO PRÁCTICO 4: EMPLEADO ---
                System.out.println("\n\n--- Caso Práctico 4: Empleado ---");
                List<Empleado> empleados = Arrays.asList(
                        new Empleado("Juan", "Ventas", 1800.0, 35),
                        new Empleado("Ana", "Desarrollo", 2500.0, 28),
                        new Empleado("Pedro", "Ventas", 2100.0, 40),
                        new Empleado("Maria", "Desarrollo", 3000.0, 32),
                        new Empleado("Luis", "RRHH", 1500.0, 25),
                        new Empleado("Eva", "Desarrollo", 2800.0, 29)
                );

                // 4.1. Empleados con salario > 2000, ordenados por salario descendente.
                System.out.println("\n4.1 Empleados con salario > 2000 (ordenados desc):");
                List<Empleado> empleadosSalarioAlto = empleados.stream()
                        .filter(e -> e.salario() > 2000)
                        .sorted(Comparator.comparing(Empleado::salario).reversed())
                        .collect(Collectors.toList());
                System.out.println(empleadosSalarioAlto);

                // 4.2. Salario promedio general.
                System.out.println("\n4.2 Salario promedio general:");
                double salarioPromedio = empleados.stream()
                        .mapToDouble(Empleado::salario)
                        .average()
                        .orElse(0.0);
                System.out.println(String.format("%.2f", salarioPromedio));

                // 4.3. Agrupar por departamento y calcular la suma de salarios.
                System.out.println("\n4.3 Suma de salarios por departamento:");
                Map<String, Double> salariosPorDepto = empleados.stream()
                        .collect(Collectors.groupingBy(
                                Empleado::departamento,
                                Collectors.summingDouble(Empleado::salario) // Suma un double por grupo
                        ));
                System.out.println(salariosPorDepto);

                // 4.4. Nombres de los 2 empleados más jóvenes.
                System.out.println("\n4.4 Nombres de los 2 empleados más jóvenes:");
                List<String> masJovenes = empleados.stream()
                        .sorted(Comparator.comparing(Empleado::edad)) // Ordena por edad ascendente
                        .limit(2)                                   // Toma los 2 primeros
                        .map(Empleado::nombre)                      // Obtiene sus nombres
                        .collect(Collectors.toList());
                System.out.println(masJovenes);
            }
        }
    }
}