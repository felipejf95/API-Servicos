package com.felipe.servicos.dto.response;

import com.felipe.servicos.entity.Usuario;

public record UsuarioResponseDTO(Long id, String login, String role) {

    public UsuarioResponseDTO(Usuario usuario) {
        this(usuario.getId(), usuario.getLogin(), usuario.getRole());
    }
}
