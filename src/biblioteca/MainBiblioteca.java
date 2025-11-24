package biblioteca;

import java.util.List;

public class MainBiblioteca {
    public static void main(String[] args) {

        // 1. Creamos una biblioteca.
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // 2. Crear al menos tres autores
        Autor a1 = new Autor("A1", "Julio Cortázar", "Argentina");
        Autor a2 = new Autor("A2", "Gabriel García Márquez", "Colombia");
        Autor a3 = new Autor("A3", "Isabel Allende", "Chile");

        // 3. Agregar 5 libros asociados a alguno de los autores
        biblioteca.agregarLibro("ISBN1", "Rayuela", 1963, a1);
        biblioteca.agregarLibro("ISBN2", "Bestiario", 1951, a1);
        biblioteca.agregarLibro("ISBN3", "Cien años de soledad", 1967, a2);
        biblioteca.agregarLibro("ISBN4", "El amor en los tiempos del cólera", 1985, a2);
        biblioteca.agregarLibro("ISBN5", "La casa de los espíritus", 1982, a3);

        // 4. Listar todos los libros con info y autor
        System.out.println("=== LISTA DE LIBROS ===");
        biblioteca.listarLibros();

        // 5. Buscar libro por ISBN
        System.out.println("=== BUSCAR LIBRO POR ISBN (ISBN3) ===");
        Libro buscado = biblioteca.buscarLibroPorIsbn("ISBN3");
        if (buscado != null) {
            buscado.mostrarInfo();
        }

        // 6. Filtrar libros por año específico
        System.out.println("=== LIBROS PUBLICADOS EN 1967 ===");
        List<Libro> anio1967 = biblioteca.filtrarLibrosPorAnio(1967);
        for (Libro l : anio1967) {
            l.mostrarInfo();
            System.out.println("------------------------");
        }

        // 7. Eliminar un libro por ISBN y listar
        System.out.println("=== ELIMINAR LIBRO ISBN2 Y LISTAR ===");
        boolean eliminado = biblioteca.eliminarLibro("ISBN2");
        System.out.println("Eliminado: " + eliminado);
        biblioteca.listarLibros();

        // 8. Mostrar cantidad total de libros
        System.out.println("=== CANTIDAD TOTAL DE LIBROS ===");
        System.out.println("Total: " + biblioteca.obtenerCantidadLibros());

        // 9. Listar todos los autores de los libros disponibles
        System.out.println("=== AUTORES DISPONIBLES ===");
        biblioteca.mostrarAutoresDisponibles();
    }
}
