package br.com.estudosjava2.agenda.service;

import br.com.estudosjava2.agenda.dto.AuthRequest;
import br.com.estudosjava2.agenda.dto.AuthResponse;
import br.com.estudosjava2.agenda.exception.BusinessException;
import br.com.estudosjava2.agenda.model.Usuario;
import br.com.estudosjava2.agenda.repository.UsuarioRepository;
import br.com.estudosjava2.agenda.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse register(AuthRequest request) {
        if (usuarioRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new BusinessException("Usuário já existe.");
        }

        Usuario novo = new Usuario();
        novo.setUsername(request.getUsername());
        novo.setPassword(passwordEncoder.encode(request.getPassword())); // BCrypt
        novo.setRole(request.getRole() != null ? (String) request.getRole() : "ROLE_USER");

        usuarioRepository.save(novo);

        String token = jwtUtil.generateToken(novo.getUsername(), List.of(novo.getRole()));
        return new AuthResponse("Bearer " + token);
    }

    public AuthResponse login(AuthRequest request) {
        Usuario user = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("Usuário inexistente ou senha inválida."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("Usuário inexistente ou senha inválida.");
        }

        String token = jwtUtil.generateToken(user.getUsername(), List.of(user.getRole()));
        return new AuthResponse("Bearer " + token);
    }
}
