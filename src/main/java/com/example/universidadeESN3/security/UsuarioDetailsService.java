package com.example.universidadeESN3.security;

import com.example.universidadeESN3.entity.Usuario;
import com.example.universidadeESN3.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        String role = (usuario.getRole() != null && !usuario.getRole().isBlank())
                ? usuario.getRole()
                : "USER";

        UserBuilder builder = User.withUsername(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(role); // Spring vai virar "ROLE_USER", "ROLE_ADMIN" etc.

        return builder.build();
    }
}
