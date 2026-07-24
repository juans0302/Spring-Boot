package com.example.demo.persistence;

import com.example.demo.database.Conexion;
import com.example.demo.models.Favoritos;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FavoritosRepository {

    public boolean guardar(Favoritos favorito) {
        String sql = "INSERT INTO favoritos (mascota_id, usuario_id) VALUES (?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, favorito.getMascotaId());
            ps.setInt(2, favorito.getUsuarioId());
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Favoritos> consultarTodos() {
        List<Favoritos> lista = new ArrayList<>();
        String sql = "SELECT id, mascota_id, usuario_id FROM favoritos";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Favoritos fav = new Favoritos();
                fav.setId(rs.getInt("id"));
                fav.setMascotaId(rs.getInt("mascota_id"));
                fav.setUsuarioId(rs.getInt("usuario_id"));
                lista.add(fav);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM favoritos WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
