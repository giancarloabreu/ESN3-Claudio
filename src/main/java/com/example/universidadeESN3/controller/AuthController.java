package com.example.universidadeESN3.controller;

import com.example.universidadeESN3.entity.Usuario;
import com.example.universidadeESN3.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        @RequestParam(value = "registro", required = false) String registro,
                        Model model) {

        if (error != null) {
            model.addAttribute("erroLogin", "Usuário ou senha inválidos.");
        }

        if (registro != null) {
            model.addAttribute("msgRegistro", "Conta criada com sucesso! Faça login.");
        }

        return "login";
    }


    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        // devolve o template src/main/resources/templates/registro.html
        return "registro";
    }

    @PostMapping("/registro")
    public String processarRegistro(Usuario usuario, Model model) {

        // valida se o username já existe
        if (usuarioRepository.findByUsername(usuario.getUsername()).isPresent()) {
            model.addAttribute("usuario", usuario);
            model.addAttribute("erro", "Nome de usuário já está em uso.");
            return "registro";
        }

        // codifica a senha antes de salvar
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        if (usuario.getRole() == null || usuario.getRole().isBlank()) {
            usuario.setRole("USER");
        }

        usuarioRepository.save(usuario);

        // depois de registrar, redireciona pro login
        return "redirect:/login?registro=sucesso";
    }
}