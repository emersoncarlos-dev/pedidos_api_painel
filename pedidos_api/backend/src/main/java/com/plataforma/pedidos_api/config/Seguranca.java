package com.plataforma.pedidos_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Seguranca {

    @Bean
    SecurityFilterChain filtros(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(a -> a
                .requestMatchers("/", "/index.html", "/error", "/actuator/health").permitAll()
                .requestMatchers(HttpMethod.GET, "/comercios", "/produtos/comercio/*").permitAll()
                .requestMatchers(HttpMethod.POST, "/pedidos", "/auth/cadastro").permitAll()
                .requestMatchers(HttpMethod.POST, "/comercios").denyAll()
                .anyRequest().authenticated())
            // o pedido do cliente é público e não usa a sessão
            .csrf(c -> c.spa().ignoringRequestMatchers("/pedidos"))
            .exceptionHandling(e -> e.authenticationEntryPoint((req, res, ex) -> res.setStatus(401)))
            .formLogin(f -> f.loginProcessingUrl("/auth/login")
                .successHandler((req, res, auth) -> res.setStatus(204))
                .failureHandler((req, res, ex) -> res.setStatus(401)))
            .logout(l -> l.logoutUrl("/auth/logout")
                .logoutSuccessHandler((req, res, auth) -> res.setStatus(204)));
        return http.build();
    }

    @Bean
    PasswordEncoder codificador() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService usuarios(JdbcTemplate jdbc) {
        return email -> jdbc.query("SELECT email, senha_hash FROM donos WHERE email = ?",
                        (rs, i) -> User.withUsername(rs.getString(1)).password(rs.getString(2)).roles("DONO").build(),
                        email.trim().toLowerCase())
                .stream().findFirst()
                .orElseThrow(() -> new UsernameNotFoundException("não encontrado"));
    }
}
