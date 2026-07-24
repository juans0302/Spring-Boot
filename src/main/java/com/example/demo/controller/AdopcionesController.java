package com.example.demo.controller;

import com.example.demo.bussineslogic.AdopcionesBusinessLogic;
import com.example.demo.models.Adopciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST que expone los endpoints (APIs) para la gestión de Adopciones.
 * Transforma las solicitudes web (HTTP GET, POST, PUT, DELETE) en llamadas a métodos
 * de la capa de lógica de negocio (AdopcionesBusinessLogic).
 */
@RestController
@RequestMapping("/api/adopciones")
@CrossOrigin("*")
public class AdopcionesController {

    @Autowired
    private AdopcionesBusinessLogic businessLogic;

    @GetMapping("/consultarTodos")
    public ResponseEntity<?> consultarTodos() {
        try {
            List<Adopciones> lista = businessLogic.consultarTodos();
            return ResponseEntity.ok(lista);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al consultar adopciones. Detalle: " + e.getMessage());
        }
    }

    /**
     * Endpoint para guardar o registrar una nueva adopción.
     *
     * @param id_usuario ID del usuario (adoptante).
     * @param id_mascota ID de la mascota a adoptar.
     * @param estado     Estado inicial de la adopción, por defecto es "pendiente".
     * @return Mensaje indicando si la operación fue exitosa o un error HTTP 500 en caso de fallo.
     */
    @PostMapping("/guardar")
    public ResponseEntity<String> guardar(
            @RequestParam("id_usuario") int id_usuario,
            @RequestParam("id_mascota") int id_mascota,
            @RequestParam(value = "estado", required = false, defaultValue = "pendiente") String estado
    ) {
        try {
            Adopciones adopciones = new Adopciones();
            adopciones.setId_usuario(id_usuario);
            adopciones.setId_mascota(id_mascota);
            adopciones.setEstado(estado);

            String mensaje = businessLogic.guardarAdopciones(adopciones);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al registrar adopción. Detalle: " + e.getMessage());
        }
    }

    @PutMapping("/actualizarEstado")
    public ResponseEntity<String> actualizarEstado(
            @RequestParam("id_adopcion") int id_adopcion,
            @RequestParam("estado") String estado
    ) {
        try {
            String mensaje = businessLogic.actualizarEstado(id_adopcion, estado);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al actualizar adopción. Detalle: " + e.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        try {
            String mensaje = businessLogic.eliminarAdopciones(id);
            return ResponseEntity.ok(mensaje);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al eliminar adopción. Detalle: " + e.getMessage());
        }
    }
}
