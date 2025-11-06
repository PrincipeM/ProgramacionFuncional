// No changes needed as the leading markdown fence does not exist.
package ejercicio4;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Ejercicio 4: Gestión de Empleados usando Streams
 *
 * Este ejercicio demuestra:
 * - filter(): para filtrar empleados por salario
 * - sorted(): con Comparator para orden descendente y ascendente
 * - average(): para calcular promedio de salarios
 * - groupingBy(): para agrupar por departamento
 * - summingDouble(): para sumar salarios de cada grupo
 * - limit(): para limitar resultados a los primeros N elementos
 */
public class EjercicioEmpleados {

    public static void ejecutar() {
        System.out.println("\n========== EJERCICIO 4: EMPLEADOS ==========\n");

        // Creación de datos de ejemplo
        List<Empleado> empleados = Arrays.asList(
            new Empleado("Ana López", "Ventas", 2500.00, 28),
            new Empleado("Carlos Méndez", "IT", 3500.00, 32),
            new Empleado("María González", "IT", 3200.00, 26),
            new Empleado("Juan Pérez", "Recursos Humanos", 2800.00, 35),
            new Empleado("Laura Martínez", "Ventas", 1800.00, 24),
            new Empleado("Pedro Rodríguez", "IT", 4000.00, 40),
            new Empleado("Sofía Fernández", "Marketing", 2200.00, 29),
            new Empleado("Diego Sánchez", "Marketing", 2100.00, 23),
            new Empleado("Valentina Díaz", "Recursos Humanos", 2600.00, 31),
            new Empleado("Martín Torres", "Ventas", 3000.00, 27)
        );

        // 1. Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados por salario descendente
        System.out.println("1. Empleados con salario mayor a $2000 (ordenados de mayor a menor):");
        List<Empleado> empleadosSalarioAlto = empleados.stream()
                // filter: filtra solo empleados con salario mayor a 2000
                .filter(empleado -> empleado.getSalario() > 2000)
                // sorted: ordena por salario de forma descendente (de mayor a menor)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .collect(Collectors.toList());

        empleadosSalarioAlto.forEach(empleado ->
            System.out.printf("   - %s (%s): $%.2f%n",
                empleado.getNombre(), empleado.getDepartamento(), empleado.getSalario())
        );

        // 2. Calcular el salario promedio general
        System.out.println("\n2. Salario promedio general:");
        // mapToDouble: convierte el Stream<Empleado> a DoubleStream extrayendo los salarios
        OptionalDouble salarioPromedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average();

        if (salarioPromedio.isPresent()) {
            System.out.printf("   Promedio: $%.2f%n", salarioPromedio.getAsDouble());
        }

        // 3. Agrupar los empleados por departamento y calcular la suma de salarios de cada uno
        System.out.println("\n3. Suma de salarios por departamento:");
        // groupingBy con summingDouble: agrupa por departamento y suma los salarios
        Map<String, Double> salariosPorDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(
                    Empleado::getDepartamento,                     // Criterio de agrupación
                    Collectors.summingDouble(Empleado::getSalario) // Operación downstream: suma
                ));

        salariosPorDepartamento.forEach((departamento, sumaTotal) ->
            System.out.printf("   %s: $%.2f%n", departamento, sumaTotal)
        );

        // 4. Obtener los nombres de los 2 empleados más jóvenes
        System.out.println("\n4. Los 2 empleados más jóvenes:");
        List<String> dosJovenes = empleados.stream()
                // sorted: ordena por edad de forma ascendente (de menor a mayor)
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                // limit: limita el resultado a los primeros 2 elementos
                .limit(2)
                // map: extrae solo los nombres
                .map(Empleado::getNombre)
                .collect(Collectors.toList());

        dosJovenes.forEach(nombre -> System.out.println("   - " + nombre));

        // Extra: Mostrar información completa de los 2 más jóvenes
        System.out.println("\n   Extra - Información completa de los 2 más jóvenes:");
        empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .forEach(empleado ->
                    System.out.printf("   - %s: %d años, %s, $%.2f%n",
                        empleado.getNombre(),
                        empleado.getEdad(),
                        empleado.getDepartamento(),
                        empleado.getSalario())
                );

        System.out.println("\n" + "=".repeat(50) + "\n");
    }
}
