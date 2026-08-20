package com.ebac.modulo65.controller;

import com.ebac.modulo65.dto.Telefono;
import com.ebac.modulo65.service.ResourceNotFoundException;
import com.ebac.modulo65.service.TelefonoService;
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
public class TelefonoController {
    private static final Logger LOGGER = LoggerFactory.getLogger(TelefonoController.class);

    @Autowired
    TelefonoService telefonoService;

    @GetMapping("/telefonos")
    public ResponseEntity<ResponseWrapper<List<Telefono>>> obtenerTelefonos() {
        LOGGER.info("Obteniendo teléfonos");
        return ResponseEntity.ok(new ResponseWrapper<>(true, "Listado de teléfonos",
                ResponseEntity.ok(telefonoService.obtenerTelefonos())));
    }

    @GetMapping("/telefonos/{id}")
    public ResponseEntity<ResponseWrapper<Telefono>> obtenerTelefonoPorId(@PathVariable int id) {
        Optional<Telefono> telefono = telefonoService.obtenerTelefonoPorId(id);
        if (telefono.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseWrapper<>(false,
                    "Teléfono no encontrado con id " + id, ResponseEntity.notFound().build()));
        }
        return ResponseEntity.ok(new ResponseWrapper<>(true, "Información del teléfono " + id,
                ResponseEntity.ok(telefono.get())));
    }

    @PostMapping("/telefonos")
    public ResponseEntity<ResponseWrapper<Telefono>> crearTelefono(@RequestBody Telefono telefono) {
        try {
            LOGGER.info("Creando teléfono");
            Telefono creado = telefonoService.crearTelefono(telefono);
            ResponseEntity<Telefono> response = ResponseEntity
                    .created(URI.create("/telefonos/" + creado.getIdTelefono())).body(creado);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    new ResponseWrapper<>(true, "Teléfono creado exitosamente", response));
        } catch (ResourceNotFoundException e) {
            LOGGER.warn("No se pudo crear el teléfono: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.notFound().build()));
        } catch (IllegalArgumentException e) {
            LOGGER.warn("No se pudo crear el teléfono: {}", e.getMessage());
            return ResponseEntity.badRequest().body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.badRequest().build()));
        }
    }

    @PutMapping("/telefonos/{id}")
    public ResponseEntity<ResponseWrapper<Telefono>> actualizarTelefono(@PathVariable int id,
                                                                         @RequestBody Telefono telefono) {
        try {
            Telefono actualizado = telefonoService.actualizarTelefono(id, telefono);
            return ResponseEntity.ok(new ResponseWrapper<>(true, "Teléfono actualizado correctamente",
                    ResponseEntity.ok(actualizado)));
        } catch (ResourceNotFoundException e) {
            LOGGER.warn("No se pudo actualizar el teléfono {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.notFound().build()));
        } catch (IllegalArgumentException e) {
            LOGGER.warn("Datos inválidos para actualizar el teléfono {}: {}", id, e.getMessage());
            return ResponseEntity.badRequest().body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.badRequest().build()));
        }
    }

    @DeleteMapping("/telefonos/{id}")
    public ResponseEntity<ResponseWrapper<Void>> eliminarTelefono(@PathVariable int id) {
        try {
            telefonoService.eliminarTelefono(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                    new ResponseWrapper<>(true, "Teléfono eliminado correctamente",
                            ResponseEntity.noContent().build()));
        } catch (ResourceNotFoundException e) {
            LOGGER.warn("No se pudo eliminar el teléfono {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseWrapper<>(false, e.getMessage(), ResponseEntity.notFound().build()));
        }
    }
}
