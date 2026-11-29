package com.ufg.laboratorio4;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

// Lee el archivo Excel con Apache POI y convierte cada fila en un Alumno
public class ExcelReader {

    // Posicion de cada columna (A = 0 ... G = 6)
    private static final int COL_CARNET = 0;
    private static final int COL_NOMBRE = 1;
    private static final int COL_APELLIDO = 2;
    private static final int COL_EDAD = 3;
    private static final int COL_CARRERA = 4;
    private static final int COL_PROMEDIO = 5;
    private static final int COL_ANIO_INGRESO = 6;

    private final DataFormatter formato = new DataFormatter();
    private FormulaEvaluator evaluador;

    // Lee la primera hoja y devuelve los alumnos validos
    public ArrayList<Alumno> leer(String ruta) throws IOException {
        File archivo = new File(ruta);
        if (!archivo.isFile()) {
            throw new IOException("No se encontro el archivo " + archivo.getAbsolutePath());
        }

        ArrayList<Alumno> alumnos = new ArrayList<>();
        int omitidas = 0;

        // WorkbookFactory abre .xlsx (y tambien .xls)
        try (FileInputStream entrada = new FileInputStream(archivo);
                Workbook libro = WorkbookFactory.create(entrada)) {

            evaluador = libro.getCreationHelper().createFormulaEvaluator();
            Sheet hoja = libro.getSheetAt(0);
            System.out.println("Hoja leida: " + hoja.getSheetName());

            // La primera fila son encabezados, se empieza en la siguiente
            for (int i = hoja.getFirstRowNum() + 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (filaVacia(fila)) {
                    continue;
                }
                try {
                    Alumno alumno = convertir(fila);
                    alumnos.add(alumno);
                    System.out.println("Fila " + (i + 1) + ": objeto Alumno creado -> "
                            + alumno.getCarnet() + " " + alumno.getNombre() + " " + alumno.getApellido());
                } catch (RuntimeException e) {
                    omitidas++;
                    System.out.println("Fila " + (i + 1) + ": omitida (" + e.getMessage() + ")");
                }
            }
        }

        System.out.println("Registros validos: " + alumnos.size() + " | Filas omitidas: " + omitidas);
        return alumnos;
    }

    // Convierte una fila en un objeto Alumno
    private Alumno convertir(Row fila) {
        String carnet = leerTexto(fila, COL_CARNET, "carnet");
        String nombre = leerTexto(fila, COL_NOMBRE, "nombre");
        String apellido = leerTexto(fila, COL_APELLIDO, "apellido");
        int edad = leerEntero(fila, COL_EDAD, "edad");
        String carrera = leerTexto(fila, COL_CARRERA, "carrera");
        double promedio = leerNumero(fila, COL_PROMEDIO, "promedio");
        int anioIngreso = leerEntero(fila, COL_ANIO_INGRESO, "anioIngreso");

        // Validaciones basicas
        if (edad <= 0) {
            throw new IllegalArgumentException("edad no valida");
        }
        if (promedio < 0 || promedio > 10) {
            throw new IllegalArgumentException("promedio fuera de 0 a 10");
        }
        if (anioIngreso <= 0) {
            throw new IllegalArgumentException("anioIngreso no valido");
        }
        return new Alumno(carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }

    // Texto de la celda (el carnet viene como numero)
    private String leerTexto(Row fila, int columna, String campo) {
        Cell celda = fila.getCell(columna);
        String valor = (celda == null) ? "" : formato.formatCellValue(celda, evaluador).trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException(campo + " vacio");
        }
        return valor;
    }

    // Numero desde celda numerica o texto
    private double leerNumero(Row fila, int columna, String campo) {
        Cell celda = fila.getCell(columna);
        CellValue valor = (celda == null) ? null : evaluador.evaluate(celda);
        if (valor == null) {
            throw new IllegalArgumentException(campo + " vacio");
        }

        double numero;
        if (valor.getCellType() == CellType.NUMERIC) {
            numero = valor.getNumberValue();
        } else if (valor.getCellType() == CellType.STRING) {
            String texto = valor.getStringValue().trim().replace(',', '.');
            if (texto.isEmpty()) {
                throw new IllegalArgumentException(campo + " vacio");
            }
            try {
                numero = Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(campo + " no es numero: " + texto);
            }
        } else {
            throw new IllegalArgumentException(campo + " no valido");
        }

        if (!Double.isFinite(numero)) {
            throw new IllegalArgumentException(campo + " no valido");
        }
        return numero;
    }

    // Entero, no acepta decimales
    private int leerEntero(Row fila, int columna, String campo) {
        double numero = leerNumero(fila, columna, campo);
        if (numero % 1 != 0) {
            throw new IllegalArgumentException(campo + " debe ser entero");
        }
        return (int) numero;
    }

    // True si la fila no tiene datos en las columnas A..G
    private boolean filaVacia(Row fila) {
        if (fila == null) {
            return true;
        }
        for (int c = COL_CARNET; c <= COL_ANIO_INGRESO; c++) {
            Cell celda = fila.getCell(c);
            if (celda != null && !formato.formatCellValue(celda).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
