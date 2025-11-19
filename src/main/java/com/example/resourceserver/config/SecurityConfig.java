package com.example.resourceserver.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // health or info endpoints open (optional)
                        .requestMatchers("/actuator/health", "/actuator/info").permitAll()

                        // READ API requires scope message.read
                        .requestMatchers(HttpMethod.GET, "/api/messages/**")
                        .hasAuthority("SCOPE_message.read")

                        // WRITE API requires scope message.write
                        .requestMatchers(HttpMethod.POST, "/api/messages/**")
                        .hasAuthority("SCOPE_message.write")

                        // everything else requires authentication
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt()
                );

        return http.build();
    }
}