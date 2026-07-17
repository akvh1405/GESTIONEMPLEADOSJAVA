package com.mycompany.gestionempleados;

// Herencia: Gerente es hijo de Empleado
public class Gerente extends Empleado {
    private String departamento;
    private double bonoAnual;

    // El orden es: nombre, id, salario, departamento, bono - igual que tu Empleado
    public Gerente(String nombre, int id, double salarioMensual, String departamento, double bonoAnual) {
        super(nombre, id, salarioMensual); // reutiliza el constructor de tu clase Empleado
        this.departamento = departamento;
        this.bonoAnual = bonoAnual;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // reutiliza tu método
        System.out.println("  -> Puesto: Gerente | Depto: " + departamento + " | Bono: $" + bonoAnual);
    }

    @Override
    public double calcularSalarioAnual() {
        return super.calcularSalarioAnual() + bonoAnual;
    }

    // Método exclusivo de Gerente
    public void asignarProyecto(String proyecto) {
        System.out.println("Gerente " + nombre + " asignó el proyecto: " + proyecto);
    }
}