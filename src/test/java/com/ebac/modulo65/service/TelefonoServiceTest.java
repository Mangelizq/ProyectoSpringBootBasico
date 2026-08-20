package com.ebac.modulo65.service;

import com.ebac.modulo65.dto.Telefono;
import com.ebac.modulo65.dto.Usuario;
import com.ebac.modulo65.repository.TelefonoRepository;
import com.ebac.modulo65.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TelefonoServiceTest {

    @Mock
    TelefonoRepository telefonoRepository;

    @Mock
    UsuarioRepository usuarioRepository;

    @InjectMocks
    TelefonoService telefonoService;

    @Test
    void noGuardaTelefonoCuandoUsuarioNoExiste() {
        Telefono telefono = telefonoDeUsuario(999);
        when(usuarioRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> telefonoService.crearTelefono(telefono));

        verify(telefonoRepository, never()).save(any());
    }

    @Test
    void guardaTelefonoCuandoUsuarioExiste() {
        Telefono telefono = telefonoDeUsuario(1);
        Usuario usuarioPersistido = usuario(1);
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(usuarioPersistido));
        when(telefonoRepository.save(telefono)).thenReturn(telefono);

        Telefono resultado = telefonoService.crearTelefono(telefono);

        assertSame(telefono, resultado);
        assertSame(usuarioPersistido, telefono.getUsuario());
        verify(telefonoRepository).save(telefono);
    }

    @Test
    void noActualizaTelefonoHaciaUsuarioInexistente() {
        Telefono telefono = telefonoDeUsuario(999);
        when(telefonoRepository.existsById(10)).thenReturn(true);
        when(usuarioRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> telefonoService.actualizarTelefono(10, telefono));

        verify(telefonoRepository, never()).save(any());
    }

    @Test
    void noActualizaTelefonoInexistente() {
        Telefono telefono = telefonoDeUsuario(1);
        when(telefonoRepository.existsById(10)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class,
                () -> telefonoService.actualizarTelefono(10, telefono));

        verify(usuarioRepository, never()).findById(any());
        verify(telefonoRepository, never()).save(any());
    }

    @Test
    void noEliminaTelefonoInexistente() {
        when(telefonoRepository.existsById(99)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> telefonoService.eliminarTelefono(99));

        verify(telefonoRepository, never()).deleteById(any());
    }

    private Telefono telefonoDeUsuario(int idUsuario) {
        Telefono telefono = new Telefono();
        telefono.setNumero("0999999999");
        telefono.setUsuario(usuario(idUsuario));
        return telefono;
    }

    private Usuario usuario(int id) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setNombre("Usuario " + id);
        usuario.setEdad(25);
        return usuario;
    }
}
