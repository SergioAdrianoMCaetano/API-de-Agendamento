package br.com.estudosjava2.agenda.config;

import br.com.estudosjava2.agenda.model.Usuario;
import br.com.estudosjava2.agenda.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdminUser(UsuarioRepository usuarioRepository, PasswordEncoder encoder) {
        return args -> {
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("123456")); // ✅ senha criptografada com BCrypt
                admin.setRole("ROLE_ADMIN");
                usuarioRepository.save(admin);
                System.out.println("✅ Usuário admin criado com sucesso.");
            } else {
                System.out.println("ℹ️ Usuário admin já existe.");
            }
        };
    }
}

