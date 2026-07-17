package com.mycompany.gestionempleados;

public class Desarrollador extends Empleado {
    private String lenguajePrincipal;
    private String nivel;

    public Desarrollador(String nombre, int id, double salarioMensual, String lenguaje, String nivel) {
        super(nombre, id, salarioMensual);
        this.lenguajePrincipal = lenguaje;
        this.nivel = nivel;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("  -> Puesto: Desarrollador | Lenguaje: " + lenguajePrincipal + " | Nivel: " + nivel);
    }

    public void programar() {
        System.out.println(nombre + " está programando en " + lenguajePrincipal);
    }
}