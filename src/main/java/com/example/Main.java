package com.example;

import com.example.console.ConsoleMenu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Clase principal de la aplicación.
 * Inicia Spring Boot y ejecuta el menú de consola.
 */
@SpringBootApplication
public class Main {
    /**
     * Método principal que inicia la aplicación Spring Boot.
     * 
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    /**
     * Bean que ejecuta el menú de consola al iniciar la aplicación.
     * 
     * @param menuConsola el menú de consola inyectado por Spring
     * @return un CommandLineRunner que inicia el menú
     */
    @Bean
    public CommandLineRunner ejecutar(ConsoleMenu menuConsola) {
        return argumentos -> {
            menuConsola.start();
        };
    }
}