package com.ebac.modulo65.controller;

import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.service.ResourceNotFoundException;
import com.ebac.modulo65.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    UsuarioService usuarioService;

    @InjectMocks
    UsuarioController usuarioController;

    @Test
    void obtenerUsuarios() {
        List<Usuario> esperados = crearUsuarios(5);
        when(usuarioService.obtenerUsuarios()).thenReturn(esperados);

        ResponseEntity<ResponseWrapper<List<Usuario>>> resultado = usuarioController.obtenerUsuarios();

        assertEquals(200, resultado.getStatusCode().value());
        assertTrue(resultado.getBody().isSuccess());
        assertSame(esperados, resultado.getBody().getResponseEntity().getBody());
    }

    @Test
    void obtenerUsuariosCuandoNoExisten() {
        when(usuarioService.obtenerUsuarios()).thenReturn(List.of());

        ResponseEntity<ResponseWrapper<List<Usuario>>> resultado = usuarioController.obtenerUsuarios();

        assertTrue(resultado.getBody().getResponseEntity().getBody().isEmpty());
        verify(usuarioService, times(1)).obtenerUsuarios();
    }

    @Test
    void obtenerUsuarioPorId() {
        Usuario esperado = crearUsuarios(1).get(0);
        when(usuarioService.obtenerUsuarioPorId(1)).thenReturn(Optional.of(esperado));

        ResponseEntity<ResponseWrapper<Usuario>> resultado = usuarioController.obtenerUsuarioPorId(1);

        assertEquals(200, resultado.getStatusCode().value());
        assertTrue(resultado.getBody().isSuccess());
        assertSame(esperado, resultado.getBody().getResponseEntity().getBody());
    }

    @Test
    void obtenerUsuarioPorIdCuandoNoExiste() {
        when(usuarioService.obtenerUsuarioPorId(1)).thenReturn(Optional.empty());

        ResponseEntity<ResponseWrapper<Usuario>> resultado = usuarioController.obtenerUsuarioPorId(1);

        assertEquals(404, resultado.getStatusCode().value());
        assertFalse(resultado.getBody().isSuccess());
        assertNull(resultado.getBody().getResponseEntity().getBody());
    }

    @Test
    void crearUsuario() {
        Usuario esperado = crearUsuarios(1).get(0);
        when(usuarioService.crearUsuario(esperado)).thenReturn(esperado);

        ResponseEntity<ResponseWrapper<Usuario>> resultado = usuarioController.crearUsuario(esperado);

        assertEquals(201, resultado.getStatusCode().value());
        assertTrue(resultado.getBody().isSuccess());
        assertSame(esperado, resultado.getBody().getResponseEntity().getBody());
    }

    @Test
    void actualizarUsuario() {
        Usuario actualizado = nuevoUsuario("Beatriz", 25);
        actualizado.setIdUsuario(5);
        when(usuarioService.actualizarUsuario(5, actualizado)).thenReturn(actualizado);

        ResponseEntity<ResponseWrapper<Usuario>> resultado =
                usuarioController.actualizarUsuario(5, actualizado);

        assertEquals(200, resultado.getStatusCode().value());
        assertTrue(resultado.getBody().isSuccess());
        assertSame(actualizado, resultado.getBody().getResponseEntity().getBody());
    }

    @Test
    void actualizarUsuarioCuandoElUsuarioNoExiste() {
        Usuario actualizado = nuevoUsuario("Beatriz", 25);
        when(usuarioService.actualizarUsuario(5, actualizado))
                .thenThrow(new ResourceNotFoundException("Usuario no encontrado con id 5"));

        ResponseEntity<ResponseWrapper<Usuario>> resultado =
                usuarioController.actualizarUsuario(5, actualizado);

        assertEquals(404, resultado.getStatusCode().value());
        assertFalse(resultado.getBody().isSuccess());
        assertNull(resultado.getBody().getResponseEntity().getBody());
    }

    @Test
    void eliminarUsuario() {
        doNothing().when(usuarioService).eliminarUsuario(1);

        ResponseEntity<ResponseWrapper<Void>> resultado = usuarioController.eliminarUsuario(1);

        assertEquals(204, resultado.getStatusCode().value());
        verify(usuarioService).eliminarUsuario(1);
    }

    @Test
    void crearUsuarioCuandoSeaMenorA18() {
        Usuario usuario = nuevoUsuario("Nombre", 10);
        doThrow(new IllegalArgumentException("No se permiten usuarios menores de 18 años"))
                .when(usuarioService).crearUsuario(usuario);

        ResponseEntity<ResponseWrapper<Usuario>> resultado = usuarioController.crearUsuario(usuario);

        assertEquals(400, resultado.getStatusCode().value());
        assertFalse(resultado.getBody().isSuccess());
    }

    @Test
    void eliminarUsuarioCuandoNoExiste() {
        doThrow(new ResourceNotFoundException("Usuario no encontrado con id 999"))
                .when(usuarioService).eliminarUsuario(999);

        ResponseEntity<ResponseWrapper<Void>> resultado = usuarioController.eliminarUsuario(999);

        assertEquals(404, resultado.getStatusCode().value());
        assertFalse(resultado.getBody().isSuccess());
        verify(usuarioService).eliminarUsuario(999);
    }

    private List<Usuario> crearUsuarios(int elementos) {
        return IntStream.rangeClosed(1, elementos)
                .mapToObj(i -> {
                    Usuario usuario = nuevoUsuario("Nombre" + i, 18 + i);
                    usuario.setIdUsuario(i);
                    return usuario;
                }).collect(Collectors.toList());
    }

    private Usuario nuevoUsuario(String nombre, int edad) {
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEdad(edad);
        return usuario;
    }
}
