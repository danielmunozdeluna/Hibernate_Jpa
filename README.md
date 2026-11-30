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
```
```sql
DROP SCHEMA if exists `BibliotecaBD`;
CREATE SCHEMA IF NOT EXISTS `BibliotecaBD` DEFAULT CHARACTER SET utf8 ;
USE `BibliotecaBD` ;

CREATE TABLE IF NOT EXISTS Autor (
    id_autor INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(45) NULL,
    apellidos VARCHAR(45) NULL
);

-- relación 1-1 con autor
CREATE TABLE IF NOT EXISTS PerfilAutor(
    id_perfil INT AUTO_INCREMENT PRIMARY KEY,
    f_id_autor INT unique NOT NULL,
    biografia VARCHAR(45) NULL,
    FOREIGN KEY (f_id_autor) REFERENCES Autor(id_autor)
);

-- relación 1-M con autor
CREATE TABLE IF NOT EXISTS Libro(
    id_libro INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(45) NOT NULL,
    anio_publicacion INT NULL,
    num_paginas INT NOT NULL,
    f_id_autor INT null,
    FOREIGN KEY (f_id_autor) REFERENCES Autor(id_autor) 
    ON DELETE SET NULL
    ON UPDATE CASCADE 
    
);

-- Tabla Categoria
CREATE TABLE IF NOT EXISTS Categoria(
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(45) not null unique
);

-- Tabla intermedia para la relación N-M entre Libro y Categoria
CREATE TABLE IF NOT EXISTS Categoria_Libro(
    id_libro INT,
    id_categoria INT,
    PRIMARY KEY (id_libro, id_categoria),
    FOREIGN KEY (id_libro) REFERENCES Libro(id_libro) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
    FOREIGN KEY (id_categoria) REFERENCES Categoria(id_categoria) 
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

```
