
import ejercicio1.EjercicioAlumnos;
import ejercicio2.EjercicioProductos;
import ejercicio3.EjercicioLibros;
import ejercicio4.EjercicioEmpleados;

public class Main {

    public static void main(String[] args) {
      
        try {
            EjercicioAlumnos.ejecutar();
            EjercicioProductos.ejecutar();
            EjercicioLibros.ejecutar();
            EjercicioEmpleados.ejecutar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
