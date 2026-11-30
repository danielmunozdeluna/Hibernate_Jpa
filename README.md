# Práctica CRUD Hibernate y MySQL (Java)

Programa Java utilizando **Hibernate (JPA)** y **MySQL** con el objetivo de realizar operaciones CRUD y gestionar relaciones entre entidades.

## Herramientas
- Java (JDK 21)
- IntelliJ IDEA
- Jakarta Persistence - Hibernate
- MySQL Server

## Estructura del proyecto

El programa está organizado en distintas clases y paquetes:
- `Main`: programa principal, contiene el menú y la lógica de ejecución del resto de clases.
- `Colores`: constantes de códigos ANSI para dar color a la salida por consola.
- `modelo`: entidades mapeadas (`Autor`, `Libro`, `Categoria`, `PerfilAutor`).
- `EJERCICIOS`:
  - `CREAR`: creación de objetos `Libro` y `Autor` desde consola.
  - `CRUD`: operaciones de inserción, consulta, actualización y eliminación sobre `Libro`.
  - `LISTAS`: consultas JPQL que devuelven listas de `Libro` y `Autor`.
  - `TAREAS`: acciones auxiliares de inserción y consulta con soporte para argumentos (`-r`):

| Actividad | Función | Explicación | Por defecto | Con opción `-r` |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Muestra autor | Muestra los autores registrados; con `-r` muestra también los libros de cada autor | `"muestra" " " "Autor"` | `"muestra" "-r" "Autor"` |
| 2 | Añadir libro | Crea y guarda un libro con autor `null` por defecto; con `-r` permite elegir un autor existente o crear uno nuevo | `"aniadir" " " "Libro"` | `"aniadir" "-r" "Libro"` |

## Cómo ejecutar el programa

> **NOTA:** Las operaciones CRUD del menú principal (opciones `1` a `5`) se realizan sobre la entidad `Libro`.

Al iniciar el programa se mostrará el siguiente menú por consola:
- **Opción 0:** ejecuta las tareas según los argumentos `String[] args` (escribe cada parámetro entre comillas en la configuración de ejecución, sin las barras verticales `|`).
- **Opción 1:** inserta un libro.
- **Opción 2:** muestra todos los libros.
- **Opción 3:** busca y muestra un libro por título.
- **Opción 4:** actualiza los datos de un libro.
- **Opción 5:** elimina un libro.

```text
----Operaciones CRUD----
0---USAR ARGUMENTOS ("aniadir" "-r" "Libro" | "muestra" "-r" "Autor" | "aniadir" " " "Libro" | "muestra" " " "Autor")
1---INSERTAR LIBRO---
2---SELECCIONAR TODOS LOS LIBROS---
3---SELECCIONAR LIBRO POR TITULO---
4---ACTUALIZAR LIBRO---
5---ELIMINAR LIBRO---
----ELIGE UNA OPCION