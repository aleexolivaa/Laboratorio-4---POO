package com.ufg.laboratorio4;

import java.util.Comparator;

// Criterios de comparacion para ordenar alumnos (interfaz Comparator)
public class ComparadoresAlumno {

    // Carnet ascendente
    public static final Comparator<Alumno> POR_CARNET = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a, Alumno b) {
            return a.getCarnet().compareTo(b.getCarnet());
        }
    };

    // Apellido ascendente (si empatan, por nombre)
    public static final Comparator<Alumno> POR_APELLIDO = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a, Alumno b) {
            int resultado = a.getApellido().compareToIgnoreCase(b.getApellido());
            if (resultado == 0) {
                resultado = a.getNombre().compareToIgnoreCase(b.getNombre());
            }
            return resultado;
        }
    };

    // Promedio descendente (si empatan, por carnet)
    public static final Comparator<Alumno> POR_PROMEDIO_DESC = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a, Alumno b) {
            // b contra a: el mayor promedio queda primero
            int resultado = Double.compare(b.getPromedio(), a.getPromedio());
            if (resultado == 0) {
                resultado = a.getCarnet().compareTo(b.getCarnet());
            }
            return resultado;
        }
    };

    // Solo guarda criterios, no se crean objetos
    private ComparadoresAlumno() {
    }
}
