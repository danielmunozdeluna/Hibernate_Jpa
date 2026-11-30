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