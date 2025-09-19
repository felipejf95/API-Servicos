package com.felipe.servicos.service;

import com.felipe.servicos.entity.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();

    public List<Usuario> listUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public Usuario addUsuario(Usuario usuario){
        usuarios.add(usuario);
        return usuario;
    }




}
