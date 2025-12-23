package com.example.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad que representa un autor en la base de datos.
 * Contiene información sobre el nombre, años de nacimiento y muerte, y los libros escritos.
 */
@Entity
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "birth_year")
    private Integer anioNacimiento;

    @Column(name = "death_year")
    private Integer anioMuerte;

    @ManyToMany(mappedBy = "autores", cascade = CascadeType.PERSIST)
    private Set<Book> libros = new HashSet<>();

    /**
     * Constructor por defecto.
     */
    public Author() {}

    /**
     * Constructor con parámetros.
     * 
     * @param nombre el nombre completo del autor
     * @param anioNacimiento el año de nacimiento del autor
     * @param anioMuerte el año de muerte del autor (puede ser null si está vivo)
     */
    public Author(String nombre, Integer anioNacimiento, Integer anioMuerte) {
        this.nombre = nombre;
        this.anioNacimiento = anioNacimiento;
        this.anioMuerte = anioMuerte;
    }

    /**
     * Obtiene el identificador único del autor.
     * 
     * @return el ID del autor
     */
    public Long getId() {
        return id;
    }

    /**
     * Establece el identificador único del autor.
     * 
     * @param id el ID del autor
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre completo del autor.
     * 
     * @return el nombre del autor
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre completo del autor.
     * 
     * @param nombre el nombre del autor
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el año de nacimiento del autor.
     * 
     * @return el año de nacimiento
     */
    public Integer getAnioNacimiento() {
        return anioNacimiento;
    }

    /**
     * Establece el año de nacimiento del autor.
     * 
     * @param anioNacimiento el año de nacimiento
     */
    public void setAnioNacimiento(Integer anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }

    /**
     * Obtiene el año de muerte del autor.
     * 
     * @return el año de muerte (null si el autor está vivo o se desconoce)
     */
    public Integer getAnioMuerte() {
        return anioMuerte;
    }

    /**
     * Establece el año de muerte del autor.
     * 
     * @param anioMuerte el año de muerte (null si el autor está vivo)
     */
    public void setAnioMuerte(Integer anioMuerte) {
        this.anioMuerte = anioMuerte;
    }

    /**
     * Obtiene el conjunto de libros escritos por el autor.
     * 
     * @return el conjunto de libros
     */
    public Set<Book> getLibros() {
        return libros;
    }

    /**
     * Establece el conjunto de libros escritos por el autor.
     * 
     * @param libros el conjunto de libros
     */
    public void setLibros(Set<Book> libros) {
        this.libros = libros;
    }

    /**
     * Verifica si el autor estaba vivo en un año específico.
     * 
     * @param anio el año a verificar
     * @return true si el autor estaba vivo en ese año, false en caso contrario
     */
    public boolean estaVivoEnAnio(int anio) {
        if (anioNacimiento == null) return false;
        if (anioMuerte == null) {
            // Si no tiene año de muerte, asumimos que podría estar vivo
            return anio >= anioNacimiento;
        }
        return anio >= anioNacimiento && anio <= anioMuerte;
    }
}

