package ejercicio2;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Ejercicio 2: Gestión de Productos usando Streams
 *
 * Este ejercicio demuestra:
 * - filter(): para filtrar productos por precio
 * - sorted(): con Comparator personalizado para orden descendente
 * - groupingBy(): para agrupar por categoría
 * - summingInt(): para sumar valores de un grupo
 * - joining(): para concatenar strings con separador
 * - averagingDouble(): para calcular promedios por grupo
 */
public class EjercicioProductos {

    public static void ejecutar() {
        System.out.println("\n========== EJERCICIO 2: PRODUCTOS ==========\n");

        // Creación de datos de ejemplo
        List<Producto> productos = Arrays.asList(
            new Producto("Laptop Dell", "Electrónica", 1200.00, 15),
            new Producto("Mouse Logitech", "Electrónica", 25.50, 50),
            new Producto("Teclado Mecánico", "Electrónica", 89.99, 30),
            new Producto("Silla Gaming", "Muebles", 350.00, 10),
            new Producto("Escritorio", "Muebles", 450.00, 5),
            new Producto("Lámpara LED", "Iluminación", 45.00, 20),
            new Producto("Monitor Samsung", "Electrónica", 280.00, 12),
            new Producto("Webcam HD", "Electrónica", 75.00, 25),
            new Producto("Estantería", "Muebles", 120.00, 8),
            new Producto("Auriculares Bluetooth", "Electrónica", 150.00, 40)
        );

        // 1. Listar los productos con precio mayor a 100, ordenados por precio descendente
        System.out.println("1. Productos con precio mayor a $100 (ordenados de mayor a menor precio):");
        List<Producto> productosMayorA100 = productos.stream()
                // filter: filtra solo productos cuyo precio sea mayor a 100
                .filter(producto -> producto.getPrecio() > 100)
                // sorted: ordena usando un Comparator que compara precios en orden descendente
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());

        productosMayorA100.forEach(producto ->
            System.out.printf("   - %s: $%.2f%n", producto.getNombre(), producto.getPrecio())
        );

        // 2. Agrupar productos por categoría y calcular el stock total
        System.out.println("\n2. Stock total por categoría:");
        // groupingBy con summingInt: agrupa por categoría y suma el stock de cada grupo
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                    Producto::getCategoria,                    // Criterio de agrupación
                    Collectors.summingInt(Producto::getStock)  // Operación downstream: suma stocks
                ));

        stockPorCategoria.forEach((categoria, stockTotal) ->
            System.out.println("   " + categoria + ": " + stockTotal + " unidades")
        );

        // 3. Generar un String separando con ";" cada producto que contenga nombre y precio
        System.out.println("\n3. String con todos los productos (nombre;precio):");
        // map: transforma cada Producto en un String con formato "nombre;precio"
        // joining: une todos los strings con el separador "; "
        String productosFormateados = productos.stream()
                .map(producto -> producto.getNombre() + ";" + String.format("%.2f", producto.getPrecio()))
                .collect(Collectors.joining("; "));

        System.out.println("   " + productosFormateados);

        // 4. Calcular el precio promedio general y por categoría
        System.out.println("\n4. Precio promedio:");

        // 4a. Promedio general
        OptionalDouble promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average();

        if (promedioGeneral.isPresent()) {
            System.out.printf("   Promedio general: $%.2f%n", promedioGeneral.getAsDouble());
        }

        // 4b. Promedio por categoría
        System.out.println("\n   Promedio por categoría:");
        // groupingBy con averagingDouble: agrupa por categoría y calcula el promedio de precios
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                    Producto::getCategoria,                         // Criterio de agrupación
                    Collectors.averagingDouble(Producto::getPrecio) // Operación downstream: promedio
                ));

        promedioPorCategoria.forEach((categoria, promedio) ->
            System.out.printf("      %s: $%.2f%n", categoria, promedio)
        );

        System.out.println("\n" + "=".repeat(50) + "\n");
    }
}
