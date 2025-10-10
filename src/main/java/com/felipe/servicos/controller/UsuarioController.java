package com.felipe.servicos.controller;

import com.felipe.servicos.dto.request.UsuarioRequestDTO;
import com.felipe.servicos.dto.response.UsuarioResponseDTO;
import com.felipe.servicos.entity.Usuario;
import com.felipe.servicos.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/servicos")

public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<UsuarioResponseDTO> getUsuarios(){
        return usuarioService.listUsuarios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUsuario(@PathVariable Long id) {
        UsuarioResponseDTO usuarioDTO = usuarioService.findById(id);
        return ResponseEntity.ok(usuarioDTO);
    }
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criarUsuario(@RequestBody UsuarioRequestDTO usuarioDTO){
        UsuarioResponseDTO usuario =  usuarioService.addUsuario(usuarioDTO);
        return ResponseEntity.ok(usuario);
    }





}
