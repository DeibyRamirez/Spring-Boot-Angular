package com.cheiviz.reservation_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * Configuración global de CORS para permitir la comunicación
 * con el frontend Angular que corre en localhost:4200.
 */
@Configuration
public class WebConfig {

    /**
     * Define el filtro CORS que se aplica a todas las rutas de la API.
     * Permite peticiones desde el origen de Angular (localhost:4200),
     * todos los headers y todos los métodos HTTP estándar.
     *
     * @return el {@link CorsFilter} configurado como bean de Spring
     */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        CorsConfiguration config = new CorsConfiguration();
        // Permite el envío de cookies/credenciales en las peticiones cross-origin
        config.setAllowCredentials(true);
        // Permite peticiones desde el frontend Angular
        config.addAllowedOrigin("http://localhost:4200");
        // Permite todos los headers (Content-Type, Authorization, etc.)
        config.addAllowedHeader("*");
        // Permite todos los métodos HTTP (GET, POST, PUT, DELETE, etc.)
        config.addAllowedMethod("*");

        // Aplica la configuración a todas las rutas
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
