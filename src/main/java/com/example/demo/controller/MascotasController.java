package com.example.demo.controller;

import com.example.demo.bussineslogic.MascotasBusinessLogic;
import com.example.demo.models.Mascotas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Controlador REST que gestiona las peticiones HTTP relacionadas con la entidad Mascotas.
 * Actúa como punto de entrada (API) para el frontend, recibiendo parámetros (ej: @RequestParam),
 * procesando subidas de archivos (MultipartFile) y delegando la lógica a MascotasBusinessLogic.
 */
@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin("*")
public class MascotasController {

    @Autowired
    private MascotasBusinessLogic mascotaBusinessLogic;

    @GetMapping("/{id}")
    public ResponseEntity<?> consultarPorId(@PathVariable int id) {
        try {
            Mascotas Mascotas = mascotaBusinessLogic.consultarPorId(id);

            if (Mascotas == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontró la Mascotas");
            }

            return ResponseEntity.ok(Mascotas);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló la base de datos al consultar Mascotas. Detalle: " + e.getMessage());
        }
    }

    @GetMapping("/consultarTodos")
    public ResponseEntity<?> consultarTodos() {
        try {
            List<Mascotas> lista = mascotaBusinessLogic.consultarTodos();
            return ResponseEntity.ok(lista);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló la base de datos al consultar todas las mascotas. Detalle: " + e.getMessage());
        }
    }

    /**
     * Endpoint para registrar una nueva mascota.
     * Recibe los datos enviados desde un formulario HTML mediante @RequestParam.
     * Si se adjunta una imagen, se guarda en el sistema de archivos local (carpeta uploads).
     *
     * @param nombre    Nombre de la mascota.
     * @param especie   Especie (ej: Perro, Gato).
     * @param raza      Raza de la mascota.
     * @param edad      Edad de la mascota.
     * @param ubicacion Ubicación (opcional).
     * @param imagen    Archivo de imagen de la mascota (opcional).
     * @param lang      Idioma para el mensaje de respuesta (enviado por Header).
     * @return Respuesta HTTP con el mensaje de éxito o error.
     */
    @PostMapping("/guardar")
    public ResponseEntity<String> guardarMascota(
            @RequestParam("nombre") String nombre,
            @RequestParam("especie") String especie,
            @RequestParam("raza") String raza,
            @RequestParam("edad") String edad,
            @RequestParam(value = "ubicacion", required = false) String ubicacion,
            @RequestParam(value = "imagen", required = false) MultipartFile imagen,
            @RequestHeader(value = "lang", defaultValue = "es") String lang
    ) {
        try {
            Mascotas Mascotas = new Mascotas();
            Mascotas.setNombre(nombre);
            Mascotas.setEspecie(especie);
            Mascotas.setRaza(raza);
            Mascotas.setEdad(edad);
            Mascotas.setUbicacion(ubicacion);

            if (imagen != null && !imagen.isEmpty()) {
                String fileName = java.util.UUID.randomUUID().toString() + "_" + imagen.getOriginalFilename();
                java.nio.file.Path path = java.nio.file.Paths.get("uploads");
                if (!java.nio.file.Files.exists(path)) {
                    java.nio.file.Files.createDirectories(path);
                }
                java.nio.file.Files.copy(imagen.getInputStream(), path.resolve(fileName), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                Mascotas.setFoto(fileName);
            }

            String mensaje = mascotaBusinessLogic.guardarMascota(Mascotas, lang);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al guardar Mascotas. Detalle: " + e.getMessage());
        }
    }

    @PutMapping("/actualizar")
    public ResponseEntity<String> actualizarMascota(
            @RequestParam("id") int id,
            @RequestParam("nombre") String nombre,
            @RequestParam("especie") String especie,
            @RequestParam("raza") String raza,
            @RequestParam("edad") String edad,
            @RequestParam(value = "ubicacion", required = false) String ubicacion,
            @RequestParam(value = "imagen", required = false) MultipartFile imagen,
            @RequestHeader(value = "lang", defaultValue = "es") String lang
    ) {
        try {
            Mascotas Mascotas = new Mascotas();
            Mascotas.setId_mascota(id);
            Mascotas.setNombre(nombre);
            Mascotas.setEspecie(especie);
            Mascotas.setRaza(raza);
            Mascotas.setEdad(edad);
            Mascotas.setUbicacion(ubicacion);

            if (imagen != null && !imagen.isEmpty()) {
                String fileName = java.util.UUID.randomUUID().toString() + "_" + imagen.getOriginalFilename();
                java.nio.file.Path path = java.nio.file.Paths.get("uploads");
                if (!java.nio.file.Files.exists(path)) {
                    java.nio.file.Files.createDirectories(path);
                }
                java.nio.file.Files.copy(imagen.getInputStream(), path.resolve(fileName), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                Mascotas.setFoto(fileName);
            }

            String mensaje = mascotaBusinessLogic.actualizarMascota(Mascotas, lang);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al actualizar Mascotas. Detalle: " + e.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarMascota(
            @PathVariable int id,
            @RequestHeader(value = "lang", defaultValue = "es") String lang
    ) {
        try {
            String mensaje = mascotaBusinessLogic.eliminarMascota(id, lang);
            return ResponseEntity.ok(mensaje);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló la base de datos al eliminar Mascotas. Detalle: " + e.getMessage());
        }
    }

    @GetMapping("/uploads/{filename:.+}")
    public ResponseEntity<org.springframework.core.io.Resource> obtenerImagen(@PathVariable String filename) {
        try {
            java.nio.file.Path file = java.nio.file.Paths.get("uploads").resolve(filename);
            org.springframework.core.io.Resource resource = new org.springframework.core.io.UrlResource(file.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
