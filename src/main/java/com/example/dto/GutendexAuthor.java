package com.example.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * DTO que representa un autor en la respuesta de la API de Gutendex.
 * Contiene información sobre el nombre, año de nacimiento y año de muerte.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexAuthor {
    private String name;
    private Integer birthYear;
    private Integer deathYear;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public Integer getDeathYear() {
        return deathYear;
    }

    public void setDeathYear(Integer deathYear) {
        this.deathYear = deathYear;
    }
}

