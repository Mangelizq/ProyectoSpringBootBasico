package com.ebac.modulo65.service;

import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UsuarioService.class);

    @Autowired
    UsuarioRepository usuarioRepository;

    public Usuario crearUsuario(Usuario usuario) {
        validarUsuario(usuario);
        LOGGER.info("Guardando un nuevo usuario");
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> obtenerUsuarioPorId(int idUsuario) {
        LOGGER.debug("Consultando usuario con id {}", idUsuario);
        return usuarioRepository.findById(idUsuario);
    }

    public List<Usuario> obtenerUsuarios() {
        LOGGER.debug("Consultando todos los usuarios");
        return usuarioRepository.findAll();
    }

    public Usuario actualizarUsuario(int id, Usuario usuario) {
        if (!usuarioRepository.existsById(id)) {
            LOGGER.warn("No se puede actualizar: usuario con id {} no encontrado", id);
            throw new ResourceNotFoundException("Usuario no encontrado con id " + id);
        }
        validarUsuario(usuario);
        usuario.setIdUsuario(id);
        LOGGER.info("Actualizando usuario con id {}", id);
        return usuarioRepository.save(usuario);
    }

    public void eliminarUsuario(int id) {
        if (!usuarioRepository.existsById(id)) {
            LOGGER.warn("No se puede eliminar: usuario con id {} no encontrado", id);
            throw new ResourceNotFoundException("Usuario no encontrado con id " + id);
        }
        LOGGER.info("Eliminando usuario con id {}", id);
        usuarioRepository.deleteById(id);
    }

    private void validarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario es obligatorio");
        }
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del usuario es obligatorio");
        }
        if (usuario.getEdad() < 18) {
            throw new IllegalArgumentException("No se permiten usuarios menores de 18 años");
        }
    }
}
