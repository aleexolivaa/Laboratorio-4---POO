package com.ufg.laboratorio4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import org.junit.jupiter.api.Test;

// Pruebas del Selection Sort con los tres criterios
class OrdenamientoTest {

    private ArrayList<Alumno> listaDesordenada() {
        ArrayList<Alumno> lista = new ArrayList<>();
        lista.add(new Alumno("2023005", "Pedro", "Ramirez", 21, "Ingenieria Electrica", 7.50, 2023));
        lista.add(new Alumno("2023001", "Carlos", "Martinez", 21, "Ingenieria en Sistemas", 8.75, 2023));
        lista.add(new Alumno("2023012", "Valeria", "Cruz", 19, "Administracion de Empresas", 9.80, 2025));
        lista.add(new Alumno("2023003", "Jose", "Hernandez", 20, "Ingenieria en Sistemas", 7.80, 2024));
        lista.add(new Alumno("2023015", "Oscar", "Aguilar", 22, "Ingenieria Industrial", 7.70, 2022));
        return lista;
    }

    // Carnets en orden, para comparar facil
    private String carnets(ArrayList<Alumno> lista) {
        StringBuilder texto = new StringBuilder();
        for (Alumno alumno : lista) {
            if (texto.length() > 0) {
                texto.append(",");
            }
            texto.append(alumno.getCarnet());
        }
        return texto.toString();
    }

    // Revisa que cada elemento vaya antes o igual que el siguiente
    private boolean estaOrdenada(ArrayList<Alumno> lista, Comparator<Alumno> criterio) {
        for (int i = 1; i < lista.size(); i++) {
            if (criterio.compare(lista.get(i - 1), lista.get(i)) > 0) {
                return false;
            }
        }
        return true;
    }

    @Test
    void ordenaPorCarnet() {
        ArrayList<Alumno> lista = listaDesordenada();
        Ordenamiento.selectionSort(lista, ComparadoresAlumno.POR_CARNET);
        assertEquals("2023001,2023003,2023005,2023012,2023015", carnets(lista));
    }

    @Test
    void ordenaPorApellido() {
        ArrayList<Alumno> lista = listaDesordenada();
        Ordenamiento.selectionSort(lista, ComparadoresAlumno.POR_APELLIDO);
        // Aguilar, Cruz, Hernandez, Martinez, Ramirez
        assertEquals("2023015,2023012,2023003,2023001,2023005", carnets(lista));
    }

    @Test
    void ordenaPorPromedioDescendente() {
        ArrayList<Alumno> lista = listaDesordenada();
        Ordenamiento.selectionSort(lista, ComparadoresAlumno.POR_PROMEDIO_DESC);
        // 9.80, 8.75, 7.80, 7.70, 7.50
        assertEquals("2023012,2023001,2023003,2023015,2023005", carnets(lista));
    }

    @Test
    void listaVaciaYDeUnElemento() {
        ArrayList<Alumno> vacia = new ArrayList<>();
        Ordenamiento.selectionSort(vacia, ComparadoresAlumno.POR_CARNET);
        assertTrue(vacia.isEmpty());

        ArrayList<Alumno> uno = new ArrayList<>();
        uno.add(new Alumno("2023001", "Carlos", "Martinez", 21, "Ingenieria en Sistemas", 8.75, 2023));
        Ordenamiento.selectionSort(uno, ComparadoresAlumno.POR_PROMEDIO_DESC);
        assertEquals("2023001", carnets(uno));
    }

    @Test
    void ordenaLosDatosDelExcel() throws Exception {
        GestionAlumnos gestion = new GestionAlumnos();
        assertEquals(20, gestion.importar("Alumnos.xlsx"));

        ArrayList<Alumno> porPromedio = gestion.ordenar(ComparadoresAlumno.POR_PROMEDIO_DESC);
        assertTrue(estaOrdenada(porPromedio, ComparadoresAlumno.POR_PROMEDIO_DESC));
        assertEquals("Cruz", porPromedio.get(0).getApellido());     // 9.80
        assertEquals("Ramirez", porPromedio.get(19).getApellido()); // 7.50

        ArrayList<Alumno> porApellido = gestion.ordenar(ComparadoresAlumno.POR_APELLIDO);
        assertTrue(estaOrdenada(porApellido, ComparadoresAlumno.POR_APELLIDO));
        assertEquals("Aguilar", porApellido.get(0).getApellido());
        assertEquals("Vasquez", porApellido.get(19).getApellido());

        // Desde el orden por apellido, vuelve al orden por carnet
        ArrayList<Alumno> porCarnet = gestion.ordenar(ComparadoresAlumno.POR_CARNET);
        assertTrue(estaOrdenada(porCarnet, ComparadoresAlumno.POR_CARNET));
        assertEquals("2023001", porCarnet.get(0).getCarnet());
        assertEquals("2023020", porCarnet.get(19).getCarnet());
        assertEquals(20, gestion.getAlumnos().size()); // no se pierde ninguno
    }
}
