package com.felipe.servicos.controller;


import com.felipe.servicos.config.TokenService;
import com.felipe.servicos.dto.TokenResponseDTO;
import com.felipe.servicos.entity.Usuario;
import com.felipe.servicos.repository.UsuarioRepository;
import com.felipe.servicos.service.UsuarioService;
import org.springframework.security.core.userdetails.User; // ✅ certo
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private AuthenticationManager authenticationManager;

   @Autowired
   private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody Usuario usuario) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(usuario.getLogin(), usuario.getSenha());
        var authentication = this.authenticationManager.authenticate(usernamePassword);

        var user = (UserDetails) authentication.getPrincipal();
        var token = tokenService.generateToken(user.getUsername());

        return ResponseEntity.ok(new TokenResponseDTO(token));
    }


    @PostMapping("/register")
    public ResponseEntity register(@RequestBody Usuario usuario) {
        Usuario novoUsuario = usuarioService.addUsuario(usuario);
        return ResponseEntity.ok().build();
    }
}
