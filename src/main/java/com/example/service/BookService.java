package com.example.service;

import com.example.dto.GutendexAuthor;
import com.example.dto.GutendexBook;
import com.example.dto.GutendexResponse;
import com.example.model.Author;
import com.example.model.Book;
import com.example.repository.AuthorRepository;
import com.example.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Servicio principal para la gestión de libros y autores.
 * Proporciona métodos para buscar, guardar y listar libros y autores.
 */
@Service
public class BookService {
    private final BookRepository repositorioLibros;
    private final AuthorRepository repositorioAutores;
    private final GutendexService servicioGutendex;

    /**
     * Constructor que inyecta las dependencias necesarias.
     * 
     * @param repositorioLibros el repositorio de libros
     * @param repositorioAutores el repositorio de autores
     * @param servicioGutendex el servicio para consumir la API de Gutendex
     */
    public BookService(BookRepository repositorioLibros, 
                      AuthorRepository repositorioAutores,
                      GutendexService servicioGutendex) {
        this.repositorioLibros = repositorioLibros;
        this.repositorioAutores = repositorioAutores;
        this.servicioGutendex = servicioGutendex;
    }

    /**
     * Busca un libro por título en la API de Gutendex y lo guarda en la base de datos.
     * Valida que el libro no exista previamente para evitar duplicados.
     * 
     * @param titulo el título del libro a buscar
     * @return el libro guardado en la base de datos
     * @throws IllegalArgumentException si el libro ya existe en la base de datos
     * @throws RuntimeException si el libro no fue encontrado en la API
     */
    @Transactional
    public Book buscarYGuardarLibro(String titulo) {
        // Verificar si el libro ya existe
        if (repositorioLibros.findByTituloIgnoreCase(titulo).isPresent()) {
            throw new IllegalArgumentException("El libro ya existe en la base de datos.");
        }

        // Buscar en la API
        GutendexResponse respuesta = servicioGutendex.buscarLibroPorTitulo(titulo).block();
        
        if (respuesta == null || respuesta.getResults() == null || respuesta.getResults().isEmpty()) {
            throw new RuntimeException("El libro no fue encontrado.");
        }

        // Tomar el primer resultado
        GutendexBook libroGutendex = respuesta.getResults().get(0);
        
        // Verificar si el libro ya existe por título exacto
        if (repositorioLibros.findByTituloIgnoreCase(libroGutendex.getTitle()).isPresent()) {
            throw new IllegalArgumentException("El libro ya existe en la base de datos.");
        }

        // Crear el libro
        Book libro = new Book();
        libro.setTitulo(libroGutendex.getTitle());
        libro.setNumeroDescargas(libroGutendex.getDownloadCount());

        // Agregar idiomas
        if (libroGutendex.getLanguages() != null) {
            libro.setIdiomas(new HashSet<>(libroGutendex.getLanguages()));
        }

        // Procesar autores
        Set<Author> autores = new HashSet<>();
        if (libroGutendex.getAuthors() != null) {
            for (GutendexAuthor autorGutendex : libroGutendex.getAuthors()) {
                Author autor = repositorioAutores.findByNombreIgnoreCase(autorGutendex.getName())
                        .orElseGet(() -> {
                            Author nuevoAutor = new Author();
                            nuevoAutor.setNombre(autorGutendex.getName());
                            nuevoAutor.setAnioNacimiento(autorGutendex.getBirthYear());
                            nuevoAutor.setAnioMuerte(autorGutendex.getDeathYear());
                            return repositorioAutores.save(nuevoAutor);
                        });
                autores.add(autor);
            }
        }
        libro.setAutores(autores);

        return repositorioLibros.save(libro);
    }

    /**
     * Obtiene todos los libros registrados en la base de datos.
     * 
     * @return lista de todos los libros
     */
    public List<Book> obtenerTodosLosLibros() {
        return repositorioLibros.findAll();
    }

    /**
     * Obtiene todos los autores registrados en la base de datos.
     * 
     * @return lista de todos los autores
     */
    public List<Author> obtenerTodosLosAutores() {
        return repositorioAutores.findAll();
    }

    /**
     * Obtiene todos los autores que estaban vivos en un año específico.
     * 
     * @param anio el año a verificar
     * @return lista de autores vivos en ese año
     */
    public List<Author> obtenerAutoresVivosEnAnio(int anio) {
        return repositorioAutores.findAutoresVivosEnAnio(anio);
    }

    /**
     * Obtiene todos los libros disponibles en un idioma específico.
     * 
     * @param idioma el código del idioma (ej: "ES", "EN", "FR", "PT")
     * @return lista de libros en ese idioma
     */
    public List<Book> obtenerLibrosPorIdioma(String idioma) {
        return repositorioLibros.findByIdioma(idioma.toUpperCase());
    }
}
