package app;

import model.Direccion;
import model.Empleado;

/**
 * Clase principal que ejecuta el sistema de la agencia Llanquihue Tour.
 * Crea instancias de empleados y muestra sus datos por consola.
 */
public class Main {

    /**
     * Metodo principal que inicia la ejecución del programa.
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        // Crear direcciones para cada empleado
        Direccion dir1 = new Direccion("Los Lagos", "Llanquihue", "Av. Los Volcanes", "450");
        Direccion dir2 = new Direccion("Los Lagos", "Puerto Montt", "Calle Urmeneta", "1230");
        Direccion dir3 = new Direccion("Los Lagos", "Frutillar", "Av. Philippi", "89");

        // Crear empleados con sus respectivas direcciones
        Empleado emp1 = new Empleado("María López", "maria.lopez@llanquihuetour.cl", "912345678", dir1, "Guía Turístico", 650000);
        Empleado emp2 = new Empleado("Carlos Muñoz", "carlos.munoz@llanquihuetour.cl", "987654321", dir2, "Administrador", 850000);
        Empleado emp3 = new Empleado("Ana Soto", "ana.soto@llanquihuetour.cl", "956781234", dir3, "Vendedora", 550000);

        // Mostrar los datos de cada empleado por consola
        System.out.println("=== Sistema Llanquihue Tour ===");
        System.out.println();
        System.out.println(emp1);
        System.out.println();
        System.out.println(emp2);
        System.out.println();
        System.out.println(emp3);
    }
}