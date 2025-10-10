package com.felipe.servicos.service;

import com.felipe.servicos.dto.request.UsuarioRequestDTO;
import com.felipe.servicos.dto.response.UsuarioResponseDTO;
import com.felipe.servicos.exception.RegraNegocioException;
import com.felipe.servicos.repository.UsuarioRepository;
import com.felipe.servicos.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {


    @Autowired
    private PasswordEncoder passwordEncoder;

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public List<UsuarioResponseDTO> listUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponseDTO::new)
                .toList();
    }

    public UsuarioResponseDTO findById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Usuário não encontrado"));
        return new UsuarioResponseDTO(usuario);
    }


    public UsuarioResponseDTO addUsuario(UsuarioRequestDTO usuarioRequestDTO){
            validar(usuarioRequestDTO);
            Usuario usuario = new Usuario(
                usuarioRequestDTO.login(),
                passwordEncoder.encode(usuarioRequestDTO.senha()),
                usuarioRequestDTO.role()
        );
            usuarioRepository.save(usuario);
            return new UsuarioResponseDTO(usuario);
    }

    public void excluir(Usuario usuario){
        Objects.requireNonNull(usuario.getId());
        usuarioRepository.deleteById(usuario.getId());
    }


    public void validar(UsuarioRequestDTO usuario){
        if(usuario == null)
            throw new RegraNegocioException("Usuario invalido");
        if(this.usuarioRepository.findBylogin(usuario.login()).isPresent())
            throw new RegraNegocioException("Usuário já existente");
        if(usuario.login() == null || usuario.login().isBlank())
            throw new RegraNegocioException("Login invalido");
        if(usuario.senha() == null || usuario.senha().isBlank())
            throw new RegraNegocioException("Senha invalida");
        if(usuario.role() == null || usuario.role().isBlank())
            throw new RegraNegocioException("Role invalida");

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
