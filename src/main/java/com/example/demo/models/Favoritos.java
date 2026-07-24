package com.example.demo.models;

public class Favoritos {
    private int id;
    private int mascotaId;
    private int usuarioId;

    public Favoritos() {}

    public Favoritos(int id, int mascotaId, int usuarioId) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.usuarioId = usuarioId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getMascotaId() { return mascotaId; }
    public void setMascotaId(int mascotaId) { this.mascotaId = mascotaId; }
    
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
}
