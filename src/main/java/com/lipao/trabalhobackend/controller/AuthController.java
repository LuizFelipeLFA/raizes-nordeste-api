package com.lipao.trabalhobackend.controller;

import com.lipao.trabalhobackend.config.TokenService;
import com.lipao.trabalhobackend.domain.Usuario;
import com.lipao.trabalhobackend.dto.LoginRequestDTO;
import com.lipao.trabalhobackend.dto.LoginResponseDTO;
import com.lipao.trabalhobackend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO body) {
        Usuario usuario = usuarioRepository.findByEmail(body.getEmail());

        if (usuario != null && passwordEncoder.matches(body.getSenha(), usuario.getSenha())) {
            String token = tokenService.gerarToken(usuario);
            return ResponseEntity.ok(new LoginResponseDTO(token));
        }

        return ResponseEntity.status(401).build();
    }
}