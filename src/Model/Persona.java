package model;

public class Persona {
    private String nombre;
    private int edad;

    // Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método normal
    public void saludar() {
        System.out.println("Hola, mi nombre es " + nombre);
    }

    // Método que retorna datos
    public String mostrarDatos() {
        return "Nombre: " + nombre + ", Edad: " + edad;
    }
}