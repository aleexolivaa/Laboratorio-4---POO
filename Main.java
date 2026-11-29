package com.ufg.laboratorio4;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Menu principal
public class Main {

    private static final String ARCHIVO_POR_DEFECTO = "Alumnos.xlsx";
    private static final String LINEA = "=".repeat(94);

    private static final Scanner entrada = new Scanner(System.in);
    private static final GestionAlumnos gestion = new GestionAlumnos();
    private static String ordenActual = "orden del Excel";

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    importar();
                    break;
                case 2:
                    mostrar("ESTUDIANTES IMPORTADOS (" + ordenActual + ")", gestion.getAlumnos());
                    break;
                case 3:
                    ordenar("por carnet ascendente", ComparadoresAlumno.POR_CARNET);
                    break;
                case 4:
                    ordenar("por apellido ascendente", ComparadoresAlumno.POR_APELLIDO);
                    break;
                case 5:
                    ordenar("por promedio descendente", ComparadoresAlumno.POR_PROMEDIO_DESC);
                    break;
                case 6:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opcion no valida, escriba un numero del 1 al 6.");
            }
        } while (opcion != 6);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("==========================================");
        System.out.println(" === GESTION DE ALUMNOS ===" );
        System.out.println("==========================================");
        System.out.println("1. Importar estudiantes desde Excel");
        System.out.println("2. Mostrar estudiantes importados");
        System.out.println("3. Ordenar por carnet (ascendente)");
        System.out.println("4. Ordenar por apellido (ascendente)");
        System.out.println("5. Ordenar por promedio (descendente)");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    // Devuelve -1 si no escriben un numero
    private static int leerOpcion() {
        if (!entrada.hasNextLine()) {
            return 6; // sin mas entrada, se sale
        }
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Opcion 1
    private static void importar() {
        System.out.print("Ruta del Excel (Enter = " + ARCHIVO_POR_DEFECTO + "): ");
        String ruta = entrada.hasNextLine() ? entrada.nextLine().trim() : "";
        ruta = ruta.replace("\"", ""); // por si pegan la ruta con comillas
        if (ruta.isEmpty()) {
            ruta = ARCHIVO_POR_DEFECTO;
        }

        System.out.println("Leyendo archivo: " + ruta);
        try {
            int total = gestion.importar(ruta);
            ordenActual = "orden del Excel";
            System.out.println("Alumnos guardados en el ArrayList: " + total);
        } catch (Exception e) {
            System.out.println("Error al leer el Excel: " + e.getMessage());
        }
    }

    // Opciones 3, 4 y 5
    private static void ordenar(String descripcion, Comparator<Alumno> criterio) {
        if (gestion.estaVacia()) {
            System.out.println("No hay alumnos. Primero use la opcion 1.");
            return;
        }
        ArrayList<Alumno> ordenados = gestion.ordenar(criterio);
        ordenActual = "ordenados " + descripcion;
        mostrar("SELECTION SORT - " + ordenActual.toUpperCase(), ordenados);
    }

    // Imprime la lista como tabla
    private static void mostrar(String titulo, ArrayList<Alumno> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay alumnos. Primero use la opcion 1.");
            return;
        }
        System.out.println();
        System.out.println(titulo + " - total: " + lista.size());
        System.out.println(LINEA);
        System.out.println("  #  " + Alumno.encabezado());
        System.out.println(LINEA);
        for (int i = 0; i < lista.size(); i++) {
            System.out.printf("%3d  %s%n", i + 1, lista.get(i));
        }
        System.out.println(LINEA);
    }
}
