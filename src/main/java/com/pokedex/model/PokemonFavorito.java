package com.pokedex.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "favoritos")
public class PokemonFavorito {

    @Id
    private String id;

    private String nombre;
    private int numero;
    private String imagen;
    private String tipo;
    private Instant fechaAgregado;

    public PokemonFavorito() {
    }

    public PokemonFavorito(
            String id,
            String nombre,
            int numero,
            String imagen,
            String tipo) {

        this.id = id;
        this.nombre = nombre;
        this.numero = numero;
        this.imagen = imagen;
        this.tipo = tipo;
        this.fechaAgregado = Instant.now();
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Instant getFechaAgregado() {
        return fechaAgregado;
    }

    public void setFechaAgregado(Instant fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }
}