package com.lipao.trabalhobackend.controller;

import com.lipao.trabalhobackend.config.TokenService;
import com.lipao.trabalhobackend.domain.Usuario;
import com.lipao.trabalhobackend.dto.LoginRequestDTO;
import com.lipao.trabalhobackend.dto.LoginResponseDTO;
import com.lipao.trabalhobackend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO body) {
        Usuario usuario = usuarioRepository.findByEmail(body.getEmail());

        // Compara o email e a senha enviados com os que estão na base de dados
        if (usuario != null && usuario.getSenha().equals(body.getSenha())) {
            String token = tokenService.gerarToken(usuario);
            return ResponseEntity.ok(new LoginResponseDTO(token));
        }

        return ResponseEntity.status(401).build();
    }
}