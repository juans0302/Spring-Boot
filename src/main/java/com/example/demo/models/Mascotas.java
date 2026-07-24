package com.example.demo.models;

/**
 * Entidad del modelo que representa a una Mascota dentro de la aplicación.
 * Contiene los atributos básicos de la mascota (nombre, raza, edad, etc.) 
 * y sus respectivos métodos Getters y Setters para acceder a la información.
 */
public class Mascotas {
    private int id_mascota;
    private String nombre;
    private String especie;
    private String raza;
    private String edad;
    private String ubicacion;
    private String foto;

    public int getId_mascota() { return id_mascota; }
    public void setId_mascota(int id_mascota) { this.id_mascota = id_mascota; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public String getEdad() { return edad; }
    public void setEdad(String edad) { this.edad = edad; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

}
