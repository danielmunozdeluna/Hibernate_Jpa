package EJERCICIOS;

import jakarta.persistence.EntityManager;
import modelo.Autor;
import modelo.Libro;

import java.util.List;

public class LISTAS {
    public static List<Libro> listaLibros(EntityManager em) {
        return em.createQuery("SELECT l FROM Libro l", Libro.class).getResultList();
    }

    public static List<Autor> listaAutores(EntityManager em) {
        return em.createQuery("SELECT DISTINCT a FROM Autor a LEFT JOIN FETCH a.libros", Autor.class).getResultList();
    }
}