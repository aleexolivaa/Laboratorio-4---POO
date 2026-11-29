package com.ufg.laboratorio4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

// Pruebas de lectura del Excel y conversion a objetos Alumno
class ExcelReaderTest {

    @TempDir
    File carpetaTemporal;

    @Test
    void leeElExcelDelDocente() throws IOException {
        ArrayList<Alumno> alumnos = new ExcelReader().leer("Alumnos.xlsx");
        assertEquals(20, alumnos.size());

        Alumno primero = alumnos.get(0);
        assertEquals("2023001", primero.getCarnet()); // en Excel es numero
        assertEquals("Carlos", primero.getNombre());
        assertEquals("Martinez", primero.getApellido());
        assertEquals(21, primero.getEdad());
        assertEquals("Ingenieria en Sistemas", primero.getCarrera());
        assertEquals(8.75, primero.getPromedio(), 0.0001);
        assertEquals(2023, primero.getAnioIngreso());

        Alumno ultimo = alumnos.get(19);
        assertEquals("2023020", ultimo.getCarnet());
        assertEquals("Alvarado", ultimo.getApellido());
    }

    @Test
    void omiteFilasVaciasEInvalidas() throws IOException {
        File archivo = new File(carpetaTemporal, "prueba.xlsx");
        try (XSSFWorkbook libro = new XSSFWorkbook();
                FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.createSheet("Datos");
            fila(hoja, 0, "Carnet", "Nombre", "Apellido", "Edad", "Carrera", "Promedio", "AnioIngreso");
            fila(hoja, 1, 100, "Ana", "Lopez", 20, "Sistemas", 9.5, 2024);          // valida
            fila(hoja, 2, "200", "Beto", "Paz", "21", "Sistemas", "8,5", "2023");   // valida, todo texto
            fila(hoja, 3, "300", "Carla", "Ruiz", "veinte", "Sistemas", 8.0, 2023); // edad no numerica
            // fila 4 vacia
            fila(hoja, 5, "400", "", "Diaz", 22, "Sistemas", 7.0, 2022);            // sin nombre
            fila(hoja, 6, "500", "Eva", "Mora", 23, "Sistemas", 11.0, 2021);        // promedio mayor a 10
            fila(hoja, 7, "600", "Fer", "Sol", 20.5, "Sistemas", 7.0, 2021);        // edad con decimales
            libro.write(salida);
        }

        ArrayList<Alumno> alumnos = new ExcelReader().leer(archivo.getPath());
        assertEquals(2, alumnos.size());
        assertEquals("100", alumnos.get(0).getCarnet());
        assertEquals("200", alumnos.get(1).getCarnet());
        assertEquals(21, alumnos.get(1).getEdad());
        assertEquals(8.5, alumnos.get(1).getPromedio(), 0.0001);
    }

    @Test
    void archivoQueNoExisteLanzaError() {
        assertThrows(IOException.class, () -> new ExcelReader().leer("no_existe.xlsx"));
    }

    // Crea una fila con valores de texto o numero
    private void fila(Sheet hoja, int numero, Object... valores) {
        Row fila = hoja.createRow(numero);
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] instanceof Number) {
                fila.createCell(i).setCellValue(((Number) valores[i]).doubleValue());
            } else {
                fila.createCell(i).setCellValue(valores[i].toString());
            }
        }
    }
}
