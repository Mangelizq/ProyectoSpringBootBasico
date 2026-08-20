package com.ebac.modulo65.service;

import com.ebac.modulo65.dto.Telefono;
import com.ebac.modulo65.repository.TelefonoRepository;
import com.ebac.modulo65.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TelefonoService {
    private static final Logger LOGGER = LoggerFactory.getLogger(TelefonoService.class);

    @Autowired
    TelefonoRepository telefonoRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    public Telefono crearTelefono(Telefono telefono) {
        validarTelefonoYUsuario(telefono);
        LOGGER.info("Guardando teléfono para el usuario con id {}", telefono.getUsuario().getIdUsuario());
        return telefonoRepository.save(telefono);
    }

    public Optional<Telefono> obtenerTelefonoPorId(int idTelefono) {
        LOGGER.debug("Consultando teléfono con id {}", idTelefono);
        return telefonoRepository.findById(idTelefono);
    }

    public List<Telefono> obtenerTelefonos() {
        LOGGER.debug("Consultando todos los teléfonos");
        return telefonoRepository.findAll();
    }

    public Telefono actualizarTelefono(int id, Telefono telefono) {
        if (!telefonoRepository.existsById(id)) {
            LOGGER.warn("No se puede actualizar: teléfono con id {} no encontrado", id);
            throw new ResourceNotFoundException("Teléfono no encontrado con id " + id);
        }
        validarTelefonoYUsuario(telefono);
        telefono.setIdTelefono(id);
        LOGGER.info("Actualizando teléfono con id {}", id);
        return telefonoRepository.save(telefono);
    }

    public void eliminarTelefono(int id) {
        if (!telefonoRepository.existsById(id)) {
            LOGGER.warn("No se puede eliminar: teléfono con id {} no encontrado", id);
            throw new ResourceNotFoundException("Teléfono no encontrado con id " + id);
        }
        LOGGER.info("Eliminando teléfono con id {}", id);
        telefonoRepository.deleteById(id);
    }

    private void validarTelefonoYUsuario(Telefono telefono) {
        if (telefono == null) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }
        if (telefono.getNumero() == null || telefono.getNumero().isBlank()
                || telefono.getNumero().length() > 15) {
            throw new IllegalArgumentException(
                    "El número de teléfono es obligatorio y debe tener máximo 15 caracteres");
        }
        if (telefono.getUsuario() == null || telefono.getUsuario().getIdUsuario() <= 0) {
            throw new IllegalArgumentException("El usuario del teléfono es obligatorio");
        }

        int idUsuario = telefono.getUsuario().getIdUsuario();
        usuarioRepository.findById(idUsuario).ifPresentOrElse(
                telefono::setUsuario,
                () -> {
                    LOGGER.warn("No se puede guardar el teléfono: el usuario {} no existe", idUsuario);
                    throw new ResourceNotFoundException(
                            "No se puede guardar el teléfono: el usuario " + idUsuario + " no existe");
                });
    }
}
