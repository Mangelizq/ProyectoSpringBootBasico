package com.ebac.modulo61.controller;

import com.ebac.modulo61.dto.Usuario;
import com.ebac.modulo61.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private UsuarioController usuarioController;

    @Test
    void deberiaObtenerTodosLosUsuarios() {
        List<Usuario> usuarios = List.of(
                crearUsuario(1L, "Ana", 28),
                crearUsuario(2L, "Luis", 35)
        );

        when(usuarioService.obtenerUsuarios()).thenReturn(usuarios);

        List<Usuario> respuesta = usuarioController.obtenerUsuarios();

        assertEquals(2, respuesta.size());
        assertSame(usuarios, respuesta);
        verify(usuarioService, times(1)).obtenerUsuarios();
    }

    @Test
    void deberiaObtenerUsuarioPorId() {
        Long id = 1L;
        Usuario usuario = crearUsuario(1L, "Ana", 28);
        when(usuarioService.obtenerUsuarioPorId(id)).thenReturn(Optional.of(usuario));

        ResponseEntity<Usuario> respuesta = usuarioController.obtenerUsuarioPorId(id);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(usuario, respuesta.getBody());
        verify(usuarioService, times(1)).obtenerUsuarioPorId(id);
    }

    @Test
    void deberiaRetornarNotFoundCuandoUsuarioNoExiste() {
        Long id = 99L;
        when(usuarioService.obtenerUsuarioPorId(id)).thenReturn(Optional.empty());

        ResponseEntity<Usuario> respuesta = usuarioController.obtenerUsuarioPorId(id);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
        verify(usuarioService, times(1)).obtenerUsuarioPorId(id);
    }

    @Test
    void deberiaCrearUsuario() throws Exception {
        Usuario entrada = crearUsuario(null, "Maria", 24);
        Usuario guardado = crearUsuario(3L, "Maria", 24);
        when(usuarioService.crearUsuario(entrada)).thenReturn(guardado);

        ResponseEntity<Usuario> respuesta = usuarioController.crearUsuario(entrada);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(URI.create("http://localhost/usuarios"), respuesta.getHeaders().getLocation());
        assertNull(respuesta.getBody());
        verify(usuarioService, times(1)).crearUsuario(entrada);
    }

    @Test
    void deberiaActualizarUsuario() {
        Long id = 5L;
        Usuario existente = crearUsuario(5L, "Julieta", 28);
        Usuario actualizado = crearUsuario(null, "Beatriz", 25);
        when(usuarioService.obtenerUsuarioPorId(id)).thenReturn(Optional.of(existente));
        doNothing().when(usuarioService).actualizarUsuario(actualizado);

        ResponseEntity<Usuario> respuesta = usuarioController.actualizarUsuario(id, actualizado);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertSame(actualizado, respuesta.getBody());
        assertEquals(5L, actualizado.getIdUsuario());
        assertEquals("Beatriz", actualizado.getNombre());
        verify(usuarioService, times(1)).obtenerUsuarioPorId(id);
        verify(usuarioService, times(1)).actualizarUsuario(actualizado);
    }

    @Test
    void deberiaRetornarNotFoundAlActualizarUsuarioInexistente() {
        Long id = 99L;
        Usuario actualizado = crearUsuario(null, "Beatriz", 25);
        when(usuarioService.obtenerUsuarioPorId(id)).thenReturn(Optional.empty());

        ResponseEntity<Usuario> respuesta = usuarioController.actualizarUsuario(id, actualizado);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
        verify(usuarioService, times(1)).obtenerUsuarioPorId(id);
        verify(usuarioService, never()).actualizarUsuario(actualizado);
    }

    @Test
    void deberiaEliminarUsuario() {
        Long id = 1L;
        doNothing().when(usuarioService).eliminarUsuario(id);

        ResponseEntity<Void> respuesta = usuarioController.eliminarUsuario(id);

        assertEquals(HttpStatus.NO_CONTENT, respuesta.getStatusCode());
        assertNull(respuesta.getBody());
        verify(usuarioService, times(1)).eliminarUsuario(id);
    }

    private Usuario crearUsuario(Long id, String nombre, int edad) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setNombre(nombre);
        usuario.setEdad(edad);
        return usuario;
    }
}
