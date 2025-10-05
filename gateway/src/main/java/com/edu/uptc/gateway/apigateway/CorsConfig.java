package com.edu.uptc.gateway.apigateway; // Asegúrate de que el paquete coincida con el de GatewayApplication

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration // 👈 Marca la clase para que Spring la use para la configuración
public class CorsConfig {

    @Bean // 👈 Define el filtro CORS
    public CorsWebFilter corsWebFilter() {
        
        CorsConfiguration corsConfig = new CorsConfiguration();
        
        // **1. Origen Permitido**
        // DEBE ser exactamente la URL de tu Angular.
        corsConfig.addAllowedOrigin("http://localhost:4200"); 
        
        // **2. Configuraciones de la Petición**
        corsConfig.addAllowedMethod("*"); // Permite todos los métodos (POST, GET, OPTIONS)
        corsConfig.addAllowedHeader("*"); // Permite todos los encabezados (Content-Type)
        corsConfig.setAllowCredentials(true); // Permite el envío de credenciales/cookies
        
        // **3. Aplicación de la Regla**
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Aplica esta configuración a TODAS las rutas (/**) que pasen por el Gateway
        source.registerCorsConfiguration("/**", corsConfig); 

        return new CorsWebFilter(source);
    }
}