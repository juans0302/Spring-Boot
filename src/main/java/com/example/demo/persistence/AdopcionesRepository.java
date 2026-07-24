package com.example.demo.persistence;

import com.example.demo.database.Conexion;
import com.example.demo.models.Adopciones;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio encargado de ejecutar las sentencias SQL nativas para la tabla adopciones.
 * Transforma los ResultSet devueltos por la base de datos en objetos Java (Adopciones)
 * y ejecuta operaciones de guardado, actualización y borrado.
 */
@Repository
public class AdopcionesRepository {

    public List<Adopciones> consultarTodos() {
        List<Adopciones> lista = new ArrayList<>();
        String sql = "SELECT * FROM adopciones";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Adopciones a = new Adopciones();
                a.setId_adopcion(rs.getInt("id_adopcion"));
                a.setId_usuario(rs.getInt("id_usuario"));
                a.setId_mascota(rs.getInt("id_mascota"));
                a.setFecha_adopcion(rs.getTimestamp("fecha_adopcion"));
                a.setEstado(rs.getString("estado"));
                a.setFecha_solicitud(rs.getTimestamp("fecha_solicitud"));
                lista.add(a);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar adopciones: " + e.getMessage(), e);
        }
        return lista;
    }

    public boolean guardarAdopciones(Adopciones adopciones) {
        String sql = "INSERT INTO adopciones (id_usuario, id_mascota, estado) VALUES (?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, adopciones.getId_usuario());
            ps.setInt(2, adopciones.getId_mascota());
            ps.setString(3, adopciones.getEstado() != null ? adopciones.getEstado() : "pendiente");
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar adopciones: " + e.getMessage(), e);
        }
    }

    public boolean actualizarEstado(int id_adopcion, String nuevoEstado) {
        String sql = "UPDATE adopciones SET estado = ? WHERE id_adopcion = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, id_adopcion);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar estado de adopciones: " + e.getMessage(), e);
        }
    }

    public boolean eliminarAdopciones(int id_adopcion) {
        String sql = "DELETE FROM adopciones WHERE id_adopcion = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id_adopcion);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar adopciones: " + e.getMessage(), e);
        }
    }
}
