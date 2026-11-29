package com.ufg.laboratorio4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

// Verifica cada criterio de comparacion
class ComparadoresAlumnoTest {

    private final Alumno ana = new Alumno("2023004", "Ana", "Garcia", 23, "Administracion de Empresas", 8.90, 2021);
    private final Alumno luis = new Alumno("2023007", "Luis", "Mendoza", 24, "Ingenieria Industrial", 8.10, 2021);

    @Test
    void carnetAscendente() {
        assertTrue(ComparadoresAlumno.POR_CARNET.compare(ana, luis) < 0);
        assertTrue(ComparadoresAlumno.POR_CARNET.compare(luis, ana) > 0);
        assertEquals(0, ComparadoresAlumno.POR_CARNET.compare(ana, ana));
    }

    @Test
    void apellidoAscendenteSinImportarMayusculas() {
        Alumno minuscula = new Alumno("2023100", "Zoe", "garcia", 20, "Ingenieria en Sistemas", 9.00, 2024);
        assertTrue(ComparadoresAlumno.POR_APELLIDO.compare(ana, luis) < 0);
        assertTrue(ComparadoresAlumno.POR_APELLIDO.compare(minuscula, luis) < 0);
    }

    @Test
    void apellidoIgualDesempataPorNombre() {
        Alumno beatriz = new Alumno("2023101", "Beatriz", "Garcia", 20, "Ingenieria en Sistemas", 9.00, 2024);
        assertTrue(ComparadoresAlumno.POR_APELLIDO.compare(ana, beatriz) < 0);
    }

    @Test
    void promedioDescendente() {
        // 8.90 va antes que 8.10
        assertTrue(ComparadoresAlumno.POR_PROMEDIO_DESC.compare(ana, luis) < 0);
        assertTrue(ComparadoresAlumno.POR_PROMEDIO_DESC.compare(luis, ana) > 0);
    }

    @Test
    void promedioIgualDesempataPorCarnet() {
        Alumno carlos = new Alumno("2023001", "Carlos", "Martinez", 21, "Ingenieria en Sistemas", 8.90, 2023);
        assertTrue(ComparadoresAlumno.POR_PROMEDIO_DESC.compare(carlos, ana) < 0);
    }
}
