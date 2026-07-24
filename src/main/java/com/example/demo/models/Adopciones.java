package com.example.demo.models;

import java.sql.Timestamp;

/**
 * Entidad del modelo que representa una Adopción en el sistema.
 * Relaciona a un usuario (adoptante) con una mascota específica
 * y mantiene el registro del estado de la solicitud y las fechas.
 */
public class Adopciones {
    private int id_adopcion;
    private int id_usuario;
    private int id_mascota;
    private Timestamp fecha_adopcion;
    private String estado;
    private Timestamp fecha_solicitud;

    public int getId_adopcion() { return id_adopcion; }
    public void setId_adopcion(int id_adopcion) { this.id_adopcion = id_adopcion; }

    public int getId_usuario() { return id_usuario; }
    public void setId_usuario(int id_usuario) { this.id_usuario = id_usuario; }

    public int getId_mascota() { return id_mascota; }
    public void setId_mascota(int id_mascota) { this.id_mascota = id_mascota; }

    public Timestamp getFecha_adopcion() { return fecha_adopcion; }
    public void setFecha_adopcion(Timestamp fecha_adopcion) { this.fecha_adopcion = fecha_adopcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Timestamp getFecha_solicitud() { return fecha_solicitud; }
    public void setFecha_solicitud(Timestamp fecha_solicitud) { this.fecha_solicitud = fecha_solicitud; }
}
