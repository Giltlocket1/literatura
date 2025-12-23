package com.example.service;

import com.example.dto.GutendexResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * Servicio para consumir la API de Gutendex.
 * Proporciona métodos para buscar libros en el catálogo de Gutendex.
 */
@Service
public class GutendexService {
    private final WebClient clienteWeb;
    private static final String URL_API_GUTENDEX = "https://gutendex.com";

    /**
     * Constructor que inicializa el cliente WebClient con la URL base de Gutendex.
     * 
     * @param constructorClienteWeb el constructor de WebClient proporcionado por Spring
     */
    public GutendexService(WebClient.Builder constructorClienteWeb) {
        this.clienteWeb = constructorClienteWeb.baseUrl(URL_API_GUTENDEX).build();
    }

    /**
     * Busca libros por título en la API de Gutendex.
     * 
     * @param titulo el título del libro a buscar
     * @return un Mono que contiene la respuesta de la API con los resultados de la búsqueda
     */
    public Mono<GutendexResponse> buscarLibroPorTitulo(String titulo) {
        return clienteWeb.get()
                .uri(constructorUri -> constructorUri
                        .path("/books/")
                        .queryParam("search", titulo)
                        .build())
                .retrieve()
                .bodyToMono(GutendexResponse.class);
    }
}

