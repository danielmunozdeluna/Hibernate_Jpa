package EJERCICIOS;

import jakarta.persistence.EntityManager;
import modelo.Libro;

public class CRUD {
    public static void insertarCRUD_Libro(EntityManager em, String titulo, Integer paginas, Integer anio) {
        try {
            Libro libro = new Libro(paginas, null, titulo, anio);
            em.getTransaction().begin();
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

    public static void seleccionarCRUD_Libro_Titulo(EntityManager em, String titulo) {
        Libro libro = LISTAS.listaLibros(em).stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);

        if (libro != null) {
            System.out.println("Libro buscado: " + libro.getTitulo() + " | ID: " + libro.getId_libro());
        } else {
            System.out.println("Libro no encontrado");
        }
    }

    public static void seleccionarCRUD_Libro_TODO(EntityManager em) {
        System.out.println("LISTA DE LOS LIBROS: ");
        LISTAS.listaLibros(em).forEach(System.out::println);
    }

    public static void actualizarCRUD_Libro(EntityManager em, Integer idLibro, String nuevoTitulo,
                                            Integer nuevasPaginas, Integer nuevoAnio) {
        try {
            em.getTransaction().begin();
            Libro libro = em.find(Libro.class, idLibro);
            if (libro != null) {
                libro.setTitulo(nuevoTitulo);
                libro.setNum_paginas(nuevasPaginas);
                libro.setAnio_publicacion(nuevoAnio);
                em.getTransaction().commit();
                System.out.println("Libro actualizado correctamente");
            } else {
                em.getTransaction().rollback();
                System.out.println("Libro con id: " + idLibro + " no encontrado");
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }

    public static void eliminarCRUD_Libro(EntityManager em, Integer idLibro) {
        try {
            em.getTransaction().begin();
            Libro libro = em.find(Libro.class, idLibro);
            if (libro != null) {
                em.remove(libro);
                em.getTransaction().commit();
                System.out.println("Libro eliminado");
            } else {
                em.getTransaction().rollback();
                System.out.println("Libro no encontrado, con id: " + idLibro);
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }
}