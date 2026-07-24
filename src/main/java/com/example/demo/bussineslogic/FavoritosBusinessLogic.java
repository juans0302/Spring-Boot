package com.example.demo.bussineslogic;

import com.example.demo.models.Favoritos;
import com.example.demo.persistence.FavoritosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoritosBusinessLogic {

    @Autowired
    private FavoritosRepository favoritosRepository;
    
    @Autowired
    private IdiomaService idiomaService;

    public String guardarFavorito(Favoritos favorito, String lang) {
        boolean guardado = favoritosRepository.guardar(favorito);
        if (guardado) {
            return idiomaService.mensaje(lang, "save_success");
        } else {
            return idiomaService.mensaje(lang, "save_error");
        }
    }

    public List<Favoritos> consultarTodos() {
        return favoritosRepository.consultarTodos();
    }

    public String eliminarFavorito(int id, String lang) {
        boolean eliminado = favoritosRepository.eliminar(id);
        if (eliminado) {
            return idiomaService.mensaje(lang, "delete_success");
        } else {
            return idiomaService.mensaje(lang, "delete_error");
        }
    }
}
