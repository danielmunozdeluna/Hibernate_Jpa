package EJERCICIOS;

import jakarta.persistence.EntityManager;
import modelo.Autor;
import modelo.Libro;

import java.util.Scanner;

public class CREAR {
    public static final Scanner sc = new Scanner(System.in);

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.println(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número entero válido.");
            }
        }
    }

    public static Libro crearLibro(EntityManager em, boolean asignar) {
        Libro libro = new Libro();
        System.out.println("Introduce el TITULO del libro: ");
        String titulo = sc.nextLine().trim();
        Integer anio = leerEntero("Introduce el AÑO DE PUBLICACION del libro: ");
        Integer paginas = leerEntero("Introduce el NUMERO DE PAGINAS del libro: ");

        libro.setTitulo(titulo);
        libro.setAnio_publicacion(anio);
        libro.setNum_paginas(paginas);

        if (asignar) {
            LISTAS.listaAutores(em).forEach(System.out::println);
            System.out.println("¿Necesitas crear el AUTOR? (SI/NO): ");
            String respuesta = sc.nextLine().trim().toUpperCase();

            if (respuesta.equals("SI")) {
                Autor nuevo = crearAutor();
                TAREAS.insertarAutor(em, nuevo);
                libro.setAutor(nuevo);
            } else {
                Integer idAutor = leerEntero("\nIntroduce el ID DE AUTOR del libro: ");
                Autor buscado = LISTAS.listaAutores(em).stream()
                        .filter(a -> a.getId_autor().equals(idAutor))
                        .findFirst()
                        .orElse(null);

                if (buscado != null) {
                    System.out.println("Autor: " + buscado.getNombre() + " " + buscado.getApellidos());
                    libro.setAutor(buscado);
                } else {
                    System.out.println("No existe el Autor- se dejará sin autor." );
                    libro.setAutor(null);
                }
            }
        } else {
            System.out.println("ID_AUTOR = null");
            libro.setAutor(null);
        }
        return libro;
    }

    public static Autor crearAutor() {
        System.out.println("Introduce el NOMBRE del autor: ");
        String nombre = sc.nextLine().trim();
        System.out.println("Introduce el APELLIDO del autor: ");
        String apellido = sc.nextLine().trim();
        return new Autor(nombre, apellido);
    }
}