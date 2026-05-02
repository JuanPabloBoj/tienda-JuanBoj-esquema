package com.juanboj.tienda.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource){
        JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);
        manager.setUsersByUsernameQuery(
                "SELECT ussername, password, estado FROM usuarios WHERE ussername = ?"
        );
        manager.setAuthoritiesByUsernameQuery(
                "SELECT ussername, CONCAT('ROLE_', rol) FROM usuarios WHERE ussername = ?"
        );
        return manager;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/register", "/register/save", "/css/**", "/js/**", "/images/**").permitAll()
                        .requestMatchers(
                                "/clientes/eliminar/**", "/productos/eliminar/**", "/usuarios/eliminar/**",
                                "/clientes/nuevo/**", "/productos/nuevo/**", "/usuarios/nuevo/**",
                                "/clientes/editar/**", "/productos/editar/**", "/usuarios/editar/**",
                                "/clientes/guardar/**", "/productos/guardar/**", "/usuarios/guardar/**"
                        ).hasRole("ADMIN")
                        .requestMatchers("/home", "/clientes/**", "/productos/**", "/usuarios/**", "/ventas/**", "/detalles/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/acceso-denegado")
                );
        return http.build();
    }
}