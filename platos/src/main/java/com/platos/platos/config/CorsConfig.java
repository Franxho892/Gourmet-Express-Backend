package com.platos.platos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

	@Bean
	public CorsFilter corsFilter() {
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		CorsConfiguration config = new CorsConfiguration();
		
		// Permitir todos los orígenes (sin credentials para evitar conflictos)
		config.addAllowedOriginPattern("*");
		
		// Permitir todos los métodos HTTP
		config.addAllowedMethod("GET");
		config.addAllowedMethod("POST");
		config.addAllowedMethod("PUT");
		config.addAllowedMethod("DELETE");
		config.addAllowedMethod("OPTIONS");
		config.addAllowedMethod("PATCH");
		
		// Permitir todos los headers
		config.addAllowedHeader("*");
		
		// Exponer headers necesarios
		config.addExposedHeader("Content-Type");
		config.addExposedHeader("Authorization");
		
		// Permitir que las solicitudes incluyan credenciales si es necesario
		config.setAllowCredentials(false);
		
		// Tiempo máximo de cache para preflight
		config.setMaxAge(3600L);
		
		// Aplicar esta configuración a todas las rutas
		source.registerCorsConfiguration("/**", config);
		
		return new CorsFilter(source);
	}
}

