package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuración para el cliente WebClient utilizado para consumir APIs externas.
 */
@Configuration
public class WebClientConfig {
    /**
     * Crea un bean de WebClient.Builder para construir clientes HTTP reactivos.
     * 
     * @return un builder de WebClient
     */
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}

