package com.mycompany.gestionempleados;

/**
 * Clase principal que ejecuta el programa, realiza la instanciación
 * de objetos y prueba los métodos definidos.
 */
public class GESTIONEMPLEADOS {
    public static void main(String[] args) {
        System.out.println("--- Inicio del Sistema de Gestión de Empleados --- \n");

  // NUEVO CÓDIGO ACTIVIDAD 3 - HERENCIA
        Gerente gerente1 = new Gerente("Ana Villanueva", 101, 25000.0, "TI", 20000.0);
        Desarrollador dev1 = new Desarrollador("Carlos Ruiz", 102, 18000.0, "Java", "Senior");

        System.out.println("\n=== PRUEBA GERENTE ===");
        gerente1.mostrarDetalles();
        System.out.println("Salario anual: $" + gerente1.calcularSalarioAnual());
        gerente1.asignarProyecto("Sistema UCNL");

        System.out.println("\n=== PRUEBA DESARROLLADOR ===");
        dev1.mostrarDetalles();
        dev1.programar();
        dev1.aplicarAumento(10);
        System.out.println("Nuevo salario anual: $" + dev1.calcularSalarioAnual());
    }
}

