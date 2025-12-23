package com.example.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad que representa un libro en la base de datos.
 * Contiene información sobre el título, idiomas, número de descargas y autores.
 */
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String titulo;

    @Column(name = "download_count")
    private Integer numeroDescargas;

    @ElementCollection
    @CollectionTable(name = "book_languages", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "language")
    private Set<String> idiomas = new HashSet<>();

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "book_authors",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> autores = new HashSet<>();

    /**
     * Constructor por defecto.
     */
    public Book() {}

    /**
     * Constructor con parámetros.
     * 
     * @param titulo el título del libro
     * @param numeroDescargas el número de descargas del libro
     */
    public Book(String titulo, Integer numeroDescargas) {
        this.titulo = titulo;
        this.numeroDescargas = numeroDescargas;
    }

    /**
     * Obtiene el identificador único del libro.
     * 
     * @return el ID del libro
     */
    public Long getId() {
        return id;
    }

    /**
     * Establece el identificador único del libro.
     * 
     * @param id el ID del libro
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el título del libro.
     * 
     * @return el título del libro
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Establece el título del libro.
     * 
     * @param titulo el título del libro
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene el número de descargas del libro.
     * 
     * @return el número de descargas
     */
    public Integer getNumeroDescargas() {
        return numeroDescargas;
    }

    /**
     * Establece el número de descargas del libro.
     * 
     * @param numeroDescargas el número de descargas
     */
    public void setNumeroDescargas(Integer numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    /**
     * Obtiene el conjunto de idiomas en los que está disponible el libro.
     * 
     * @return el conjunto de códigos de idioma (ej: "ES", "EN", "FR")
     */
    public Set<String> getIdiomas() {
        return idiomas;
    }

    /**
     * Establece el conjunto de idiomas del libro.
     * 
     * @param idiomas el conjunto de códigos de idioma
     */
    public void setIdiomas(Set<String> idiomas) {
        this.idiomas = idiomas;
    }

    /**
     * Obtiene el conjunto de autores del libro.
     * 
     * @return el conjunto de autores
     */
    public Set<Author> getAutores() {
        return autores;
    }

    /**
     * Establece el conjunto de autores del libro.
     * 
     * @param autores el conjunto de autores
     */
    public void setAutores(Set<Author> autores) {
        this.autores = autores;
    }
}

