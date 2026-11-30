package EJERCICIOS;

import jakarta.persistence.EntityManager;
import modelo.Autor;
import modelo.Libro;

public class TAREAS {
    public static void insertarLibro(EntityManager em, String[] args) {
        boolean asignar = args.length >= 2 && args[1].trim().equals("-r");
        Libro libro = CREAR.crearLibro(em, asignar);

        try {
            em.getTransaction().begin();
            if (libro.getAutor() != null && libro.getAutor().getId_autor() != null) {
                Autor autorGestionado = em.merge(libro.getAutor());
                libro.setAutor(autorGestionado);
            }
            em.persist(libro);
            em.getTransaction().commit();
            System.out.println("Libro insertado\n");
            System.out.println("Estado actual de la Base de Datos: ");
            LISTAS.listaLibros(em).forEach(System.out::println);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }

    public static void insertarAutor(EntityManager em, Autor obj) {
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
            System.out.println("Autor insertado\n");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }

    public static void muestraAUTOR(EntityManager em, String[] args) {
        boolean conLibros = args.length >= 2 && args[1].trim().equals("-r");
        if (conLibros) {
            LISTAS.listaAutores(em).forEach(a ->
                    System.out.println("AUTOR: " + a.getNombre() + " " + a.getApellidos() + " | LIBROS: " + a.getLibros())
            );
        } else {
            LISTAS.listaAutores(em).forEach(System.out::println);
        }
    }
}