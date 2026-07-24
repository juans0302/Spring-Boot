package com.example.demo.persistence;

import com.example.demo.database.Conexion;
import com.example.demo.models.Mascotas;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Repositorio encargada de la persistencia de datos (DAO - Data Access Object).
 * Es la única capa que interactúa directamente con la Base de Datos MySQL usando JDBC puro.
 * Contiene consultas preparadas (Prepared Statements) para prevenir inyecciones SQL.
 */
@Repository
public class MascotasRepository {

    public Mascotas consultarPorId(int id_mascota) {
        String sql = "SELECT * FROM mascotas WHERE id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_mascota);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Mascotas m = new Mascotas();
                m.setId_mascota(rs.getInt("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("tipo"));
                m.setRaza(rs.getString("raza"));
                m.setEdad(rs.getString("edad"));
                m.setUbicacion(rs.getString("ubicacion"));
                m.setFoto(rs.getString("foto"));
                return m;
            }

        } catch (Exception e) {
            throw new RuntimeException("Error al consultar Mascotas: " + e.getMessage(), e);
        }

        return null;
    }

    public List<Mascotas> consultarTodos() {
        List<Mascotas> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascotas";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Mascotas m = new Mascotas();
                m.setId_mascota(rs.getInt("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("tipo"));
                m.setRaza(rs.getString("raza"));
                m.setEdad(rs.getString("edad"));
                m.setUbicacion(rs.getString("ubicacion"));
                m.setFoto(rs.getString("foto"));
                lista.add(m);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error al consultar todas las mascotas: " + e.getMessage(), e);
        }

        return lista;
    }

    public boolean guardarMascota(Mascotas Mascotas) {
        String sql = "INSERT INTO mascotas (nombre, tipo, raza, edad, ubicacion, foto, id_refugio) VALUES (?, ?, ?, ?, ?, ?, 1)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, Mascotas.getNombre());
            ps.setString(2, Mascotas.getEspecie());
            ps.setString(3, Mascotas.getRaza());
            ps.setString(4, Mascotas.getEdad());
            ps.setString(5, Mascotas.getUbicacion());
            ps.setString(6, Mascotas.getFoto());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar Mascotas: " + e.getMessage(), e);
        }
    }

    public boolean actualizarMascota(Mascotas Mascotas) {
        String sql;
        if (Mascotas.getFoto() != null) {
            sql = "UPDATE mascotas SET nombre = ?, tipo = ?, raza = ?, edad = ?, ubicacion = ?, foto = ? WHERE id = ?";
        } else {
            sql = "UPDATE mascotas SET nombre = ?, tipo = ?, raza = ?, edad = ?, ubicacion = ? WHERE id = ?";
        }
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, Mascotas.getNombre());
            ps.setString(2, Mascotas.getEspecie());
            ps.setString(3, Mascotas.getRaza());
            ps.setString(4, Mascotas.getEdad());
            ps.setString(5, Mascotas.getUbicacion());
            if (Mascotas.getFoto() != null) {
                ps.setString(6, Mascotas.getFoto());
                ps.setInt(7, Mascotas.getId_mascota());
            } else {
                ps.setInt(6, Mascotas.getId_mascota());
            }
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar Mascotas: " + e.getMessage(), e);
        }
    }

    public boolean eliminarMascota(int id_mascota) {
        String sql = "DELETE FROM mascotas WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id_mascota);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar Mascotas: " + e.getMessage(), e);
        }
    }
}
