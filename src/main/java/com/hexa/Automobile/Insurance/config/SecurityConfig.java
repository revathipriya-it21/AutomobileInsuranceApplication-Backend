package com.hexa.Automobile.Insurance.config;

import com.hexa.Automobile.Insurance.security.JwtRequestFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtRequestFilter jwtRequestFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Enabling CORS
                .cors(cors -> cors.configurationSource(request -> corsConfigurationSource().getCorsConfiguration(request)))

                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // Authentication
                        .requestMatchers("/api/auth/**").permitAll()

                        // Proposals
                        .requestMatchers("/api/proposals/create", "/api/proposals/my").hasRole("USER")
                        .requestMatchers("/api/proposals/all", "/api/proposals/*/status").hasAnyRole("OFFICER")

                        // Policies
                        .requestMatchers("/api/policies/my").hasRole("USER")
                        .requestMatchers("/api/policies/all").hasAnyRole("OFFICER", "ADMIN")

                        // Payments
                        .requestMatchers("/api/payments/create", "/api/payments/my").hasRole("USER")
                        .requestMatchers("/api/payments/policy/**","/api/payments/all", "/api/payments/*/status").hasAnyRole("OFFICER", "ADMIN")

                        // Claims
                        .requestMatchers("/api/claims/create", "/api/claims/my").hasRole("USER")
                        .requestMatchers("/api/claims/all", "/api/claims/*/status").hasAnyRole("OFFICER", "ADMIN")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public UrlBasedCorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOrigins(Arrays.asList("http://localhost:3000"));
        config.setAllowedHeaders(Arrays.asList("Origin", "Content-Type", "Accept", "Authorization"));
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
