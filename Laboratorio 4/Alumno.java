package com.ufg.laboratorio4;

// Representa a un estudiante
public class Alumno {

    private String carnet;
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private int anioIngreso;

    // Constructor vacio
    public Alumno() {
    }

    // Constructor con todos los datos
    public Alumno(String carnet, String nombre, String apellido, int edad,
            String carrera, double promedio, int anioIngreso) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
        this.anioIngreso = anioIngreso;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public int getAnioIngreso() {
        return anioIngreso;
    }

    public void setAnioIngreso(int anioIngreso) {
        this.anioIngreso = anioIngreso;
    }

    // Titulos de columna, mismo ancho que toString()
    public static String encabezado() {
        return String.format("%-10s %-12s %-12s %4s  %-28s %8s %8s",
                "CARNET", "NOMBRE", "APELLIDO", "EDAD", "CARRERA", "PROMEDIO", "INGRESO");
    }

    // Representacion textual: una fila con todas las propiedades
    @Override
    public String toString() {
        return String.format("%-10s %-12s %-12s %4d  %-28s %8.2f %8d",
                carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }
}
