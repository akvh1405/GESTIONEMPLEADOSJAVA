package com.mycompany.gestionempleados;
/**
 * Clase que representa a un empleado en el sistema.
 * Aplica los conceptos de atributos, constructores y métodos.
 */
public class Empleado {
    // 1. Definición de atributos (variables de instancia)
    private String nombre;
    private int id;
    private double salarioMensual;

    // 2. Constructor: Inicializa los atributos al instanciar el objeto
    public Empleado(String nombre, int id, double salarioMensual) {
        this.nombre = nombre;
        this.id = id;
        this.salarioMensual = salarioMensual;
    }

    // 3. Método para mostrar la información del empleado
    public void mostrarDetalles() {
        System.out.println("ID: " + id + " | Empleado: " + nombre + " | Salario Mensual: $" + salarioMensual);
    }

    // 4. Método con lógica: Calcula el salario anual (Salario * 12)
    public double calcularSalarioAnual() {
        return this.salarioMensual * 12;
    }

    // 5. Método para aplicar un aumento porcentual al salario
    public void aplicarAumento(double porcentaje) {
        if (porcentaje > 0) {
            this.salarioMensual += this.salarioMensual * (porcentaje / 100);
            System.out.println("¡Aumento aplicado exitosamente a " + nombre + "!");
        }
    }
}
