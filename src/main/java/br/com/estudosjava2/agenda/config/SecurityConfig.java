package br.com.estudosjava2.agenda.config;

import br.com.estudosjava2.agenda.security.JwtAuthenticationFilter;
import br.com.estudosjava2.agenda.security.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtUtil jwtUtil;
    public SecurityConfig(JwtUtil jwtUtil) { this.jwtUtil = jwtUtil; }

    @Bean
    public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        var jwtFilter = new JwtAuthenticationFilter(jwtUtil);

        http.csrf(csrf -> csrf.disable())
        	.authorizeHttpRequests(auth -> auth
        	    .requestMatchers(
        	        "/auth/**",
        	        "/swagger-ui/**",
        	        "/swagger-ui.html",
        	        "/swagger-ui/index.html",
        	        "/v3/api-docs/**",
        	        "/api-docs/**",
        	        "/swagger-resources/**",
        	        "/webjars/**",
        	        "/configuration/**",
        	        "/error"
        	    ).permitAll()
        	    .requestMatchers(HttpMethod.GET, "/clientes/**", "/agendamentos/**").authenticated()
        	    .requestMatchers(HttpMethod.POST, "/clientes/**", "/agendamentos/**").authenticated()
        	    .requestMatchers(HttpMethod.DELETE, "/agendamentos/**").authenticated()
        	    .anyRequest().authenticated()
        	)
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
