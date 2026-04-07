package com.springedu.manager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Permitir recursos estáticos y consola H2
                        .requestMatchers("/css/**", "/js/**", "/login/**", "/images/**", "/h2-console/**").permitAll()
                        // Restringir creación, edición y borrado solo a ADMIN (Estudiantes y Cursos)
                        .requestMatchers("/estudiantes/nuevo", "/estudiantes/editar/**", "/estudiantes/eliminar/**")
                        .hasRole("ADMIN")
                        .requestMatchers("/cursos/nuevo", "/cursos/editar/**", "/cursos/eliminar/**").hasRole("ADMIN")
                        // El resto de vistas (listados) accesibles para cualquier logueado
                        .anyRequest().authenticated())
                // Dentro de SecurityConfig.java, busca la sección .formLogin y cámbiala por
                // esto:
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/estudiantes", true)
                        .permitAll())
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll())
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails user = User.builder()
                .username("estudiante")
                .password(passwordEncoder().encode("12345"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }
}