# Laboratorio 4 - POO y Estructuras de Datos

Universidad Francisco Gavidia - Docente: MBA. Rene Antonio Iraheta Reyes

Aplicacion de consola hecha en Java con Maven, De 3 Integrantes ya que por la situacion que nos encontramos en Alemania solo podiamos trabajar los 3 en conjunto. Lee el archivo `Alumnos.xlsx` con **Apache POI**,
convierte cada fila en un objeto `Alumno`, los guarda en un `ArrayList<Alumno>` y los ordena con
**Selection Sort** usando criterios hechos con `Comparator`.

## Integrantes
| Rol | Nombre | Carnet | Correo Institucional | 
|-----|--------|--------|-------|
| Eduardo: repositorio, GitHub Projects, Main, POO: clase Alumno, GestionAlumnos | Eduardo Oliva | OG100226 | ei.aleexolivaa@ufg.edu.sv
| Walter: Importacion de Excel: ExcelReader,Algoritmo de ordenamiento: Ordenamiento  | Walter Valladares | TV100126 | ei.waltertrigueros0132@ufg.edu.sv
| Jorge: Comparadores: ComparadoresAlumno | Jorge Parra | PD100326 | ei.jorgeparra@ufg.Edu.sv 


## Requisitos

- JDK 17 o superior.
- Apache NetBeans (ya trae Maven) o Maven 3.9 o superior.
- Internet la primera vez, para que Maven descargue Apache POI.

## Como ejecutar

1. Descomprimir el ZIP.
2. En NetBeans ir a **File > Open Project** y elegir la carpeta `Laboratorio4POO`.
3. Clic derecho sobre el proyecto > **Clean and Build**. La primera vez descarga las librerias y corre las pruebas.
4. Clic derecho sobre el proyecto > **Run** (o F6).
5. El menu sale en la ventana **Output**. Ahi mismo se escribe el numero de la opcion y se da Enter.
6. En la opcion 1 solo dar Enter para usar `Alumnos.xlsx` (esta en la raiz del proyecto).
   Tambien se puede escribir la ruta de otro archivo Excel.

Como ejecutar desde la terminal lol

Desde la carpeta del proyecto:

```
mvn compile exec:java
```

Para correr las pruebas:

```
mvn test
```

Menu

```
1. Importar estudiantes desde Excel
2. Mostrar estudiantes importados
3. Ordenar por carnet (ascendente)
4. Ordenar por apellido (ascendente)
5. Ordenar por promedio (descendente)
6. Salir
```

- La opcion 1 muestra cada fila leida y el objeto `Alumno` que se creo con ella.
- Las opciones 3, 4 y 5 ordenan el `ArrayList` con Selection Sort y muestran el resultado.
- La opcion 2 muestra la lista en su orden actual 
- El Excel ya viene ordenado por carnet. Para ver que la opcion 3 si reordena, primero utilizen la 4 o la 5.

Formato del Excel

- La fila 1 tiene los encabezados y no se toma como registro.
- Columnas en este orden: `Carnet | Nombre | Apellido | Edad | Carrera | Promedio | AnioIngreso (No hay ñ es AñoIngreso) `
- Las filas vacias se ignoran. Las filas con datos invalidos (campo vacio, edad o promedio que no es
  numero, promedio fuera de 0 a 10) se omiten y en consola se avisa cual fila fue y por que.
- El carnet viene como numero en el Excel, pero se guarda como texto (`String`).

## Estructura del proyecto

```
Laboratorio4POO/
|-- pom.xml                          configuracion de Maven (Apache POI y JUnit)
|-- Alumnos.xlsx                     archivo Excel usado para las pruebas
|-- ENLACES_GITHUB.txt               enlaces al repositorio y al tablero
|-- README.md
`-- src/
    |-- main/java/com/ufg/laboratorio4/
    |   |-- Alumno.java              datos del estudiante
    |   |-- ExcelReader.java         lee el Excel con Apache POI
    |   |-- ComparadoresAlumno.java  criterios con Comparator
    |   |-- Ordenamiento.java        Selection Sort
    |   |-- GestionAlumnos.java      maneja el ArrayList
    |   `-- Main.java                menu principal
    |-- main/resources/log4j2.xml    evita avisos de log de POI en la consola
    `-- test/java/com/ufg/laboratorio4/
        |-- ExcelReaderTest.java
        |-- ComparadoresAlumnoTest.java
        `-- OrdenamientoTest.java
```

Que hace cada clase

- **Alumno**: carnet, nombre, apellido, edad, carrera, promedio y anioIngreso, con constructores,
  getters, setters y `toString()`.
- **ExcelReader**: abre el archivo con `WorkbookFactory`, recorre las filas desde la segunda,
  lee cada celda y crea un `Alumno` por cada fila valida.
- **ComparadoresAlumno**: tres `Comparator<Alumno>`: carnet ascendente, apellido ascendente
  (si se repite, por nombre) y promedio descendente (si se repite, por carnet).
- **Ordenamiento**: `selectionSort(ArrayList<Alumno> lista, Comparator<Alumno> criterio)`.
  En cada vuelta busca el alumno que debe ir primero segun el criterio y lo intercambia con el
  de la posicion actual. No se usa `Collections.sort` ni `List.sort`.
- **GestionAlumnos**: guarda el `ArrayList<Alumno>`, importa desde Excel y manda a ordenar.
- **Main**: menu con `Scanner` que coordina todo.

Pruebas Justincase 

13 pruebas con JUnit 5:

- `ExcelReaderTest`: lee el Excel del docente (20 alumnos) y revisa que se omitan filas invalidas.
- `ComparadoresAlumnoTest`: revisa cada criterio de comparacion.
- `OrdenamientoTest`: revisa el Selection Sort con los tres criterios.

Enlaces

Los enlaces al repositorio y al tablero de GitHub Projects estan en `ENLACES_GITHUB.txt`.
