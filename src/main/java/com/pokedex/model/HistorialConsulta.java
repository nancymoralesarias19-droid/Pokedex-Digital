package com.pokedex.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "historial")
public class HistorialConsulta {

    @Id
    private String id;

    private String nombre;
    private int numero;
    private String imagen;
    private Instant fechaConsulta;

    public HistorialConsulta() {
    }

    public HistorialConsulta(
            String nombre,
            int numero,
            String imagen) {

        this.nombre = nombre;
        this.numero = numero;
        this.imagen = imagen;
        this.fechaConsulta = Instant.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Instant getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(Instant fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }
}
