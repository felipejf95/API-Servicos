package com.felipe.servicos.controller;

import com.felipe.servicos.entity.Usuario;
import com.felipe.servicos.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teste")

public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping("/get")
    public List<Usuario> getUsuarios(){
        return usuarioService.listUsuarios();
    }

    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario usuario){
        return usuarioService.addUsuario(usuario);
    }

}
