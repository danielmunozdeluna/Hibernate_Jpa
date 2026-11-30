import EJERCICIOS.CRUD;
import EJERCICIOS.TAREAS;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BibliotecaPU");
        EntityManager em = emf.createEntityManager();
        try {
            ejecutar(em, args);
        } finally {
            if (em.isOpen()) em.close();
            if (emf.isOpen()) emf.close();
        }
    }
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.println(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(Colores.Red + "Introduce un número entero válido." + Colores.Reset);
            }
        }
    }
    public static void ejecutar(EntityManager em, String[] args) {
        System.out.println(Colores.Green + "----Operaciones CRUD----");
        System.out.println("0---USAR ARGUMENTOS (\"aniadir\" \"-r\" \"Libro\" | \"muestra\" \"-r\" \"Autor\" | \"aniadir\" \" \" \"Libro\" | \"muestra\" \" \" \"Autor\")");
        System.out.println("1---INSERTAR LIBRO---");
        System.out.println("2---SELECCIONAR TODOS LOS LIBROS---");
        System.out.println("3---SELECCIONAR LIBRO POR TITULO---");
        System.out.println("4---ACTUALIZAR LIBRO---");
        System.out.println("5---ELIMINAR LIBRO---");
        System.out.println("----ELIGE UNA OPCION" + Colores.Reset);

        int opcion = leerEntero("Opción:");
        switch (opcion) {
            case 0:
                if (args.length < 3) {
                    System.out.println(Colores.Red + "Faltan argumentos. Ejemplo: aniadir -r Libro" + Colores.Reset);
                    break;
                }
                if (args[0].equals("muestra") && args[2].equals("Autor")) {
                    System.out.println(Colores.Purple + "EJECUTANDO MUESTRA AUTOR" + Colores.Reset);
                    TAREAS.muestraAUTOR(em, args);
                } else if (args[0].equals("aniadir") && args[2].equals("Libro")) {
                    System.out.println(Colores.Purple + "EJECUTANDO ANIADIR LIBRO" + Colores.Reset);
                    TAREAS.insertarLibro(em, args);
                } else {
                    System.out.println(Colores.Yellow + "Combinación de argumentos no reconocida." + Colores.Reset);
                }
                break;
            case 1: {
                System.out.println(Colores.Purple + "Introduce el TITULO del libro: ");
                String titulo = sc.nextLine().trim();
                Integer anio = leerEntero("Introduce el AÑO DE PUBLICACION del libro: ");
                Integer paginas = leerEntero("Introduce el NUMERO DE PAGINAS del libro: " + Colores.Reset);
                CRUD.insertarCRUD_Libro(em, titulo, paginas, anio);
                break;
            }
            case 2:
                CRUD.seleccionarCRUD_Libro_TODO(em);
                break;
            case 3: {
                System.out.println(Colores.Purple + "Introduce el TITULO del libro: " + Colores.Reset);
                String titulo2 = sc.nextLine().trim();
                CRUD.seleccionarCRUD_Libro_Titulo(em, titulo2);
                break;
            }
            case 4: {
                Integer id = leerEntero(Colores.Purple + "Introduce el ID del libro a actualizar: ");
                System.out.println("Introduce el nuevo TITULO del libro: ");
                String t = sc.nextLine().trim();
                Integer a = leerEntero("Introduce el nuevo AÑO DE PUBLICACION del libro: ");
                Integer p = leerEntero("Introduce el nuevo NUMERO DE PAGINAS del libro: " + Colores.Reset);
                CRUD.actualizarCRUD_Libro(em, id, t, p, a);
                break;
            }
            case 5: {
                Integer idEliminar = leerEntero(Colores.Purple + "Introduce el ID del libro a eliminar: " + Colores.Reset);
                CRUD.eliminarCRUD_Libro(em, idEliminar);
                break;
            }
            default:
                System.out.println(Colores.Red + "Opción no válida." + Colores.Reset);
                break;
        }
    }
}