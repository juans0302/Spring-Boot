package com.example.demo.controller;

import com.example.demo.bussineslogic.FavoritosBusinessLogic;
import com.example.demo.models.Favoritos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favoritos")
@CrossOrigin("*")
public class FavoritosController {

    @Autowired
    private FavoritosBusinessLogic favoritosBusinessLogic;

    @PostMapping("/guardar")
    public ResponseEntity<String> guardar(
            @RequestParam("mascotaId") int mascotaId,
            @RequestParam("usuarioId") int usuarioId,
            @RequestHeader(value = "lang", defaultValue = "es") String lang
    ) {
        try {
            Favoritos favorito = new Favoritos();
            favorito.setMascotaId(mascotaId);
            favorito.setUsuarioId(usuarioId);
            String mensaje = favoritosBusinessLogic.guardarFavorito(favorito, lang);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al guardar favorito. Detalle: " + e.getMessage());
        }
    }

    @GetMapping("/consultarTodos")
    public ResponseEntity<?> consultarTodos() {
        try {
            List<Favoritos> lista = favoritosBusinessLogic.consultarTodos();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al consultar favoritos. Detalle: " + e.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(
            @PathVariable int id,
            @RequestHeader(value = "lang", defaultValue = "es") String lang
    ) {
        try {
            String mensaje = favoritosBusinessLogic.eliminarFavorito(id, lang);
            return ResponseEntity.ok(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error 500: Falló al eliminar favorito. Detalle: " + e.getMessage());
        }
    }
}
