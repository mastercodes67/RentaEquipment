package com.batuhanakpinar.rentaequipment.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.HttpSecurityBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

// --> http://localhost:8080/swagger-ui/index.html

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Dışarıdan gelen isteklere izin ver
                .authorizeHttpRequests(auth -> auth
                        // Swagger ve API dokümantasyon yollarına herkes erişebilsin:
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                        // Diğer her şey için şimdilik izin ver (Geliştirme aşaması bittiğinde burayı kapatacağız)
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}
