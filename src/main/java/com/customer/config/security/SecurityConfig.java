package com.customer.config.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.customer.config.jwt.JwtAuthFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtFilter;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, CorsConfig corsConfig) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(
                auth -> auth
                // Endpoints públicos
                .requestMatchers("/error", "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**", "/actuator/info", "/actuator/health").permitAll()
                
                // REGION - Solo ADMIN puede crear, modificar y cambiar estado
                .requestMatchers(HttpMethod.GET, "/region").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.GET, "/region/active").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.GET, "/region/{id}").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.POST, "/region").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/region/{id}").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/region/{id}/enable").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/region/{id}/disable").hasAuthority("ADMIN")
                
                // CUSTOMER - ADMIN puede todo, CUSTOMER solo consulta y modifica su propio perfil
                .requestMatchers(HttpMethod.GET, "/customer").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.GET, "/customer/{id}").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.POST, "/customer").hasAuthority("CUSTOMER")
                .requestMatchers(HttpMethod.PUT, "/customer/{id}").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.PATCH, "/customer/{id}/enable").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/customer/{id}/disable").hasAuthority("ADMIN")
                
                // CUSTOMER IMAGE - ADMIN y CUSTOMER pueden subir imágenes
                .requestMatchers(HttpMethod.POST, "/customer-image").hasAnyAuthority("ADMIN", "CUSTOMER")
                
                // CART ITEM - Solo CUSTOMER puede agregar productos a su carrito
                .requestMatchers(HttpMethod.POST, "/cart-item").hasAuthority("CUSTOMER")
                
                // CART ITEM
                .requestMatchers(HttpMethod.POST, "/cart-item").hasAuthority("CUSTOMER")
                .requestMatchers(HttpMethod.GET, "/cart-item/{customer_id}").hasAnyAuthority("ADMIN", "CUSTOMER")

                // NUEVOS ENDPOINTS PARA ELIMINAR
                .requestMatchers(HttpMethod.DELETE, "/cart-item/{id}").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.DELETE, "/cart-item/clear/{customer_id}").hasAnyAuthority("ADMIN", "CUSTOMER")
                
                .requestMatchers(HttpMethod.GET, "/cart-item/{customer_id}").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers(HttpMethod.POST, "/cart-item").hasAuthority("CUSTOMER")
                
                // Cualquier otra petición requiere autenticación
                .anyRequest().authenticated()
                )
        .cors(cors -> cors.configurationSource(corsConfig))
        .httpBasic(AbstractHttpConfigurer::disable)
        .formLogin(form -> form.disable())
        .sessionManagement(httpSecuritySessionManagementConfigurer -> 
            httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}