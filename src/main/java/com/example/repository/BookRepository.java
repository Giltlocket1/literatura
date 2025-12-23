package com.example.repository;

import com.example.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Book.
 * Proporciona métodos para buscar libros en la base de datos.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    /**
     * Busca un libro por título (sin distinguir mayúsculas/minúsculas).
     * 
     * @param titulo el título del libro a buscar
     * @return un Optional con el libro encontrado, o vacío si no existe
     */
    Optional<Book> findByTituloIgnoreCase(String titulo);

    /**
     * Busca todos los libros que están disponibles en un idioma específico.
     * 
     * @param idioma el código del idioma (ej: "ES", "EN", "FR")
     * @return lista de libros en ese idioma
     */
    @Query("SELECT DISTINCT b FROM Book b WHERE :idioma MEMBER OF b.idiomas")
    List<Book> findByIdioma(String idioma);
}

