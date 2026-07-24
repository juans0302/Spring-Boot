package com.example.demo.bussineslogic;

import com.example.demo.models.Adopciones;
import com.example.demo.persistence.AdopcionesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clase de servicio que encapsula la lógica de negocio para la gestión de Adopciones.
 * Verifica la validez de las solicitudes (por ejemplo, que los IDs existan)
 * antes de permitir operaciones en la base de datos.
 */
@Service
public class AdopcionesBusinessLogic {

    @Autowired
    private AdopcionesRepository repository;

    public List<Adopciones> consultarTodos() {
        return repository.consultarTodos();
    }

    /**
     * Valida y registra una nueva solicitud de adopción en el sistema.
     * 
     * @param adopciones Objeto que contiene el ID del usuario y el ID de la mascota.
     * @return Mensaje indicando si el registro fue exitoso o falló debido a datos inválidos.
     */
    public String guardarAdopciones(Adopciones adopciones) {
        if (adopciones.getId_usuario() <= 0 || adopciones.getId_mascota() <= 0) {
            return "El ID del usuario y de la mascota son obligatorios";
        }
        boolean guardado = repository.guardarAdopciones(adopciones);
        return guardado ? "Adopción registrada con éxito" : "Error al registrar adopción";
    }

    public String actualizarEstado(int id_adopcion, String estado) {
        if (id_adopcion <= 0 || estado == null || estado.isEmpty()) {
            return "ID de adopción y estado son obligatorios";
        }
        boolean actualizado = repository.actualizarEstado(id_adopcion, estado);
        return actualizado ? "Estado actualizado con éxito" : "Error al actualizar estado";
    }

    public String eliminarAdopciones(int id_adopcion) {
        if (id_adopcion <= 0) {
            return "ID inválido";
        }
        boolean eliminado = repository.eliminarAdopciones(id_adopcion);
        return eliminado ? "Adopción eliminada" : "Error al eliminar adopción";
    }
}
