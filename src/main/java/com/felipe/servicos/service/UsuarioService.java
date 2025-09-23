package com.felipe.servicos.service;

import com.felipe.servicos.exception.RegraNegocioException;
import com.felipe.servicos.repository.UsuarioRepository;
import com.felipe.servicos.entity.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public List<Usuario> listUsuarios() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }


    public Usuario addUsuario(Usuario usuario){
        validar(usuario);
        return usuarioRepository.save(usuario);
    }

    public void excluir(Usuario usuario){
        Objects.requireNonNull(usuario.getId());
        usuarioRepository.deleteById(usuario.getId());
    }


    public void validar(Usuario usuario){
        if(usuario.getLogin() == null || usuario.getLogin().isBlank())
            throw new RegraNegocioException("Login invalido");

        if(usuario.getSenha() == null || usuario.getSenha().isBlank())
            throw new RegraNegocioException("Senha vazia");

    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findBylogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario nao encontrado"));

        String[] roles = usuario.isAdmin()
                ? new String[]{ "ADMIN", "USER"}
                : new String[]{ "USER"};

        return User
                .builder()
                .username(usuario.getLogin())
                .password(usuario.getSenha())
                .roles(roles)
                .build();
    }
}
