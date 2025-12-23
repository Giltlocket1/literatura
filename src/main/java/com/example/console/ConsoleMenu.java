package com.example.console;

import com.example.model.Author;
import com.example.model.Book;
import com.example.service.BookService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

/**
 * Componente que gestiona el menú de consola de la aplicación.
 * Proporciona una interfaz de usuario interactiva para todas las funcionalidades.
 */
@Component
public class ConsoleMenu {
    private final BookService servicioLibros;
    private final Scanner scanner;

    /**
     * Constructor que inyecta el servicio de libros.
     * 
     * @param servicioLibros el servicio para gestionar libros y autores
     */
    public ConsoleMenu(BookService servicioLibros) {
        this.servicioLibros = servicioLibros;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia el menú principal de la aplicación.
     * Muestra las opciones disponibles y procesa la entrada del usuario.
     */
    public void start() {
        boolean ejecutando = true;
        
        while (ejecutando) {
            mostrarMenu();
            int opcion = leerEntero();
            
            try {
                switch (opcion) {
                    case 1:
                        buscarLibro();
                        break;
                    case 2:
                        listarLibros();
                        break;
                    case 3:
                        listarAutores();
                        break;
                    case 4:
                        listarAutoresVivosEnAnio();
                        break;
                    case 5:
                        listarLibrosPorIdioma();
                        break;
                    case 0:
                        ejecutando = false;
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, elija una opción del menú.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            if (ejecutando) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }

    /**
     * Muestra el menú principal con todas las opciones disponibles.
     */
    private void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Buscar libro por título");
        System.out.println("2. Listar libros registrados");
        System.out.println("3. Listar autores registrados");
        System.out.println("4. Listar autores vivos en un año");
        System.out.println("5. Listar libros por idioma");
        System.out.println("0. Salir");
        System.out.print("Elija una opción: ");
    }

    /**
     * Permite al usuario buscar un libro por título y guardarlo en la base de datos.
     */
    private void buscarLibro() {
        System.out.print("\nIngrese el nombre del libro que desea buscar: ");
        String titulo = scanner.nextLine().trim();
        
        if (titulo.isEmpty()) {
            System.out.println("El título no puede estar vacío.");
            return;
        }

        try {
            Book libro = servicioLibros.buscarYGuardarLibro(titulo);
            System.out.println("\n✓ Libro registrado exitosamente:");
            mostrarDetallesLibro(libro);
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
    }

    /**
     * Lista todos los libros registrados en la base de datos.
     */
    private void listarLibros() {
        List<Book> libros = servicioLibros.obtenerTodosLosLibros();
        
        if (libros.isEmpty()) {
            System.out.println("\nNo hay libros registrados en la base de datos.");
            return;
        }

        System.out.println("\n=== LIBROS REGISTRADOS ===");
        for (Book libro : libros) {
            mostrarDetallesLibro(libro);
            System.out.println();
        }
    }

    /**
     * Lista todos los autores registrados en la base de datos.
     */
    private void listarAutores() {
        List<Author> autores = servicioLibros.obtenerTodosLosAutores();
        
        if (autores.isEmpty()) {
            System.out.println("\nNo hay autores registrados en la base de datos.");
            return;
        }

        System.out.println("\n=== AUTORES REGISTRADOS ===");
        for (Author autor : autores) {
            System.out.println("- " + autor.getNombre() + 
                (autor.getAnioNacimiento() != null ? " (" + autor.getAnioNacimiento() + 
                (autor.getAnioMuerte() != null ? " - " + autor.getAnioMuerte() : "") + ")" : ""));
        }
    }

    /**
     * Permite al usuario buscar autores que estaban vivos en un año específico.
     */
    private void listarAutoresVivosEnAnio() {
        System.out.print("\nIngrese el año: ");
        int anio = leerEntero();
        
        List<Author> autores = servicioLibros.obtenerAutoresVivosEnAnio(anio);
        
        if (autores.isEmpty()) {
            System.out.println("\nNo hay autores vivos en el año " + anio + ".");
            return;
        }

        System.out.println("\n=== AUTORES VIVOS EN " + anio + " ===");
        for (Author autor : autores) {
            System.out.println("- " + autor.getNombre());
        }
    }

    /**
     * Permite al usuario buscar libros por código de idioma.
     */
    private void listarLibrosPorIdioma() {
        System.out.print("\nIngrese el código del idioma (ES, EN, FR, PT, etc.): ");
        String idioma = scanner.nextLine().trim().toUpperCase();
        
        if (idioma.isEmpty()) {
            System.out.println("El código de idioma no puede estar vacío.");
            return;
        }

        List<Book> libros = servicioLibros.obtenerLibrosPorIdioma(idioma);
        
        if (libros.isEmpty()) {
            System.out.println("\nNo hay libros en el idioma " + idioma + ".");
            return;
        }

        System.out.println("\n=== LIBROS EN " + idioma + " ===");
        for (Book libro : libros) {
            mostrarDetallesLibro(libro);
            System.out.println();
        }
    }

    /**
     * Muestra los detalles completos de un libro.
     * 
     * @param libro el libro del cual mostrar los detalles
     */
    private void mostrarDetallesLibro(Book libro) {
        System.out.println("Título: " + libro.getTitulo());
        
        if (!libro.getAutores().isEmpty()) {
            System.out.print("Autor(es): ");
            boolean primero = true;
            for (Author autor : libro.getAutores()) {
                if (!primero) System.out.print(", ");
                System.out.print(autor.getNombre());
                primero = false;
            }
            System.out.println();
        }
        
        if (!libro.getIdiomas().isEmpty()) {
            System.out.print("Idioma(s): ");
            boolean primero = true;
            for (String idioma : libro.getIdiomas()) {
                if (!primero) System.out.print(", ");
                System.out.print(idioma);
                primero = false;
            }
            System.out.println();
        }
        
        if (libro.getNumeroDescargas() != null) {
            System.out.println("Número de descargas: " + libro.getNumeroDescargas());
        }
    }

    /**
     * Lee un número entero de la entrada del usuario.
     * Valida que la entrada sea un número válido.
     * 
     * @return el número entero ingresado por el usuario
     */
    private int leerEntero() {
        while (true) {
            try {
                String entrada = scanner.nextLine().trim();
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido: ");
            }
        }
    }
}
