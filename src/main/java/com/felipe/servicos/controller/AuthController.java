package com.felipe.servicos.controller;


import com.felipe.servicos.config.TokenService;
import com.felipe.servicos.dto.request.UsuarioRequestDTO;
import com.felipe.servicos.dto.response.TokenResponseDTO;
import com.felipe.servicos.dto.response.UsuarioResponseDTO;
import com.felipe.servicos.entity.Usuario;
import com.felipe.servicos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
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
    public ResponseEntity login(@RequestBody UsuarioRequestDTO usuario) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(usuario.login(), usuario.senha());
        var authentication = this.authenticationManager.authenticate(usernamePassword);

        var user = (UserDetails) authentication.getPrincipal();
        var token = tokenService.generateToken(user.getUsername());

        return ResponseEntity.ok(new TokenResponseDTO(token));
    }


    @PostMapping("/register")
    public ResponseEntity register(@RequestBody UsuarioRequestDTO usuario) {
        usuarioService.addUsuario(usuario);
        return ResponseEntity.ok().build();
    }
}
