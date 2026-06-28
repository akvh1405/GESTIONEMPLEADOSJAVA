package com.mycompany.gestionempleados;

/**
 * Clase principal que ejecuta el programa, realiza la instanciación
 * de objetos y prueba los métodos definidos.
 */
public class GESTIONEMPLEADOS {
    public static void main(String[] args) {
        System.out.println("--- Inicio del Sistema de Gestión de Empleados --- \n");

        // 1. Instanciación de objetos usando el constructor
        Empleado empleado1 = new Empleado("Ana Gómez", 101, 2500.0);
        Empleado empleado2 = new Empleado("Carlos Ruiz", 102, 1800.0);

        // 2. Prueba de métodos: Mostrar estado inicial
        System.out.println("Estado Inicial:");
        empleado1.mostrarDetalles();
        empleado2.mostrarDetalles();
        System.out.println();

        // 3. Prueba de métodos: Calcular salarios anuales
        System.out.println("Cálculo de Salarios Anuales:");
        System.out.println("El empleado " + 101 + " gana al año: $" + empleado1.calcularSalarioAnual());
        System.out.println("El empleado " + 102 + " gana al año: $" + empleado2.calcularSalarioAnual());
        System.out.println();

        // 4. Prueba de métodos: Aplicar aumento y verificar cambios
        System.out.println("Modificación de datos:");
        empleado1.aplicarAumento(10); // Aumento del 10%
        empleado1.mostrarDetalles();
    }
}

