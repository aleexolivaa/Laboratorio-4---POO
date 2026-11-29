package com.ufg.laboratorio4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

// Administra el ArrayList de alumnos y sus operaciones
public class GestionAlumnos {

    private final ArrayList<Alumno> alumnos = new ArrayList<>();
    private final ExcelReader lector = new ExcelReader();

    // Importa desde Excel; reemplaza lo importado antes
    public int importar(String ruta) throws IOException {
        ArrayList<Alumno> nuevos = lector.leer(ruta);
        alumnos.clear();
        alumnos.addAll(nuevos);
        return alumnos.size();
    }

    // Lista en su orden actual
    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public boolean estaVacia() {
        return alumnos.isEmpty();
    }

    // Ordena el ArrayList con Selection Sort y el criterio dado
    public ArrayList<Alumno> ordenar(Comparator<Alumno> criterio) {
        Ordenamiento.selectionSort(alumnos, criterio);
        return alumnos;
    }
}
