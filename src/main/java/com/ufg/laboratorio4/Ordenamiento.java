package com.ufg.laboratorio4;

import java.util.ArrayList;
import java.util.Comparator;

// Algoritmo de ordenamiento por seleccion (Selection Sort) hecho a mano
public class Ordenamiento {

    // Ordena la lista segun el criterio recibido
    public static void selectionSort(ArrayList<Alumno> lista, Comparator<Alumno> criterio) {
        int n = lista.size();

        for (int i = 0; i < n - 1; i++) {
            // Busca el que debe ir en la posicion i
            int posMenor = i;
            for (int j = i + 1; j < n; j++) {
                if (criterio.compare(lista.get(j), lista.get(posMenor)) < 0) {
                    posMenor = j;
                }
            }

            // Intercambio
            if (posMenor != i) {
                Alumno temporal = lista.get(i);
                lista.set(i, lista.get(posMenor));
                lista.set(posMenor, temporal);
            }
        }
    }

    // Solo tiene metodos estaticos
    private Ordenamiento() {
    }
}
