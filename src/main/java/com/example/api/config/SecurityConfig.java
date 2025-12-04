package com.example.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disables CSRF protection (common for stateless REST APIs)
            .csrf(csrf -> csrf.disable()) 

            // Authorize all requests for now (we'll change this later)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            );

        // Build and return the security filter chain
        return http.build();
    }
}