package com.example.repository;

import com.example.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Author.
 * Proporciona métodos para buscar autores en la base de datos.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    /**
     * Busca un autor por nombre (sin distinguir mayúsculas/minúsculas).
     * 
     * @param nombre el nombre del autor a buscar
     * @return un Optional con el autor encontrado, o vacío si no existe
     */
    Optional<Author> findByNombreIgnoreCase(String nombre);

    /**
     * Busca todos los autores que estaban vivos en un año específico.
     * 
     * @param anio el año a verificar
     * @return lista de autores vivos en ese año
     */
    @Query("SELECT DISTINCT a FROM Author a WHERE " +
           "(a.anioNacimiento IS NOT NULL AND :anio >= a.anioNacimiento) AND " +
           "(a.anioMuerte IS NULL OR :anio <= a.anioMuerte)")
    List<Author> findAutoresVivosEnAnio(@Param("anio") int anio);
}

