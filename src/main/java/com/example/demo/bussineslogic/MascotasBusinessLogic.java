package com.example.demo.bussineslogic;

import com.example.demo.models.Mascotas;
import com.example.demo.persistence.MascotasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clase de servicio que encapsula las reglas de negocio para la entidad Mascotas.
 * Actúa como intermediaria entre el controlador (API) y el repositorio (Base de Datos).
 * Se encarga de validar los datos antes de interactuar con el repositorio
 * y de traducir los mensajes de error o éxito según el idioma solicitado.
 */
@Service
public class MascotasBusinessLogic {

    @Autowired
    private IdiomaService idiomaService;

    @Autowired
    private MascotasRepository repository;

    public Mascotas consultarPorId(int id_mascota) {
        return repository.consultarPorId(id_mascota);
    }

    public List<Mascotas> consultarTodos() {
        return repository.consultarTodos();
    }

    /**
     * Guarda una nueva mascota en la base de datos tras validar sus datos.
     *
     * @param Mascotas Objeto con los datos de la mascota a guardar.
     * @param lang     Idioma en el que se devolverá el mensaje (ej. "es", "en").
     * @return Mensaje de éxito o error traducido.
     */
    public String guardarMascota(Mascotas Mascotas, String lang) {
        String validacion = validar(Mascotas, lang);
        if (validacion != null) return validacion;

        boolean guardado = repository.guardarMascota(Mascotas);
        return idiomaService.mensaje(lang, guardado ? "save_success" : "save_error");
    }

    public String actualizarMascota(Mascotas Mascotas, String lang) {
        if (Mascotas.getId_mascota() <= 0) return idiomaService.mensaje(lang, "update_error");

        String validacion = validar(Mascotas, lang);
        if (validacion != null) return validacion;

        boolean actualizado = repository.actualizarMascota(Mascotas);
        return idiomaService.mensaje(lang, actualizado ? "update_success" : "update_error");
    }

    public String eliminarMascota(int id_mascota, String lang) {
        if (id_mascota <= 0) return idiomaService.mensaje(lang, "delete_error");

        boolean eliminado = repository.eliminarMascota(id_mascota);
        return idiomaService.mensaje(lang, eliminado ? "delete_success" : "delete_error");
    }

    /**
     * Método auxiliar privado para validar que los datos de la mascota sean correctos
     * antes de realizar cualquier operación en la base de datos.
     *
     * @param Mascotas Objeto mascota a validar.
     * @param lang     Idioma para el mensaje de error.
     * @return Un mensaje de error si la validación falla, o null si todo es correcto.
     */
    private String validar(Mascotas Mascotas, String lang) {
        if (Mascotas.getNombre() == null || Mascotas.getNombre().trim().isEmpty()) {
            return idiomaService.mensaje(lang, "required_name");
        }
        return null;
    }
}
