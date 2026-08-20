package com.ebac.modulo65.controller;

import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.service.ResourceNotFoundException;
import com.ebac.modulo65.service.UsuarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
public class UsuarioController {
    private static final Logger LOGGER = LoggerFactory.getLogger(UsuarioController.class);

    @Autowired
    UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public ResponseEntity<ResponseWrapper<List<Usuario>>> obtenerUsuarios() {
        LOGGER.info("Obteniendo usuarios");
        ResponseWrapper<List<Usuario>> wrapper = new ResponseWrapper<>(true, "Listado de usuarios",
                ResponseEntity.ok(usuarioService.obtenerUsuarios()));
        return ResponseEntity.ok(wrapper);
    }

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<ResponseWrapper<Usuario>> obtenerUsuarioPorId(@PathVariable int id) {
        LOGGER.info("Obteniendo usuario por id {}", id);
        Optional<Usuario> usuario = usuarioService.obtenerUsuarioPorId(id);
        if (usuario.isEmpty()) {
            LOGGER.warn("Usuario con id {} no encontrado", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseWrapper<>(false,
                    "Usuario no encontrado con id " + id, ResponseEntity.notFound().build()));
        }
        return ResponseEntity.ok(new ResponseWrapper<>(true, "Información del usuario " + id,
                ResponseEntity.ok(usuario.get())));
    }

    @PostMapping("/usuarios")
    public ResponseEntity<ResponseWrapper<Usuario>> crearUsuario(@RequestBody Usuario usuario) {
        try {
            LOGGER.info("Creando usuario");
            Usuario creado = usuarioService.crearUsuario(usuario);
            ResponseEntity<Usuario> response = ResponseEntity
                    .created(URI.create("/usuarios/" + creado.getIdUsuario())).body(creado);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    new ResponseWrapper<>(true, "Usuario creado exitosamente", response));
        } catch (IllegalArgumentException e) {
            LOGGER.warn("No se pudo crear el usuario: {}", e.getMessage());
            return ResponseEntity.badRequest().body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.badRequest().build()));
        }
    }

    @PutMapping("/usuarios/{id}")
    public ResponseEntity<ResponseWrapper<Usuario>> actualizarUsuario(@PathVariable int id,
            @RequestBody Usuario usuario) {
        try {
            Usuario actualizado = usuarioService.actualizarUsuario(id, usuario);
            return ResponseEntity.ok(new ResponseWrapper<>(true, "Usuario actualizado correctamente",
                    ResponseEntity.ok(actualizado)));
        } catch (ResourceNotFoundException e) {
            LOGGER.warn("No se pudo actualizar el usuario {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.notFound().build()));
        } catch (IllegalArgumentException e) {
            LOGGER.warn("Datos inválidos para actualizar el usuario {}: {}", id, e.getMessage());
            return ResponseEntity.badRequest().body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.badRequest().build()));
        }
    }

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<ResponseWrapper<Void>> eliminarUsuario(@PathVariable int id) {
        try {
            usuarioService.eliminarUsuario(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                    new ResponseWrapper<>(true, "Usuario eliminado correctamente",
                            ResponseEntity.noContent().build()));
        } catch (ResourceNotFoundException e) {
            LOGGER.warn("No se pudo eliminar el usuario {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.notFound().build()));
        }
    }
}
