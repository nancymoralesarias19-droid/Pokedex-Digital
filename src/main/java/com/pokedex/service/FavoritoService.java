package com.pokedex.service;

import java.util.List;
import java.util.Map;

import com.pokedex.model.PokemonFavorito;
import com.pokedex.repository.PokemonFavoritoRepository;

import org.springframework.stereotype.Service;

@Service
public class FavoritoService {

    private final PokemonFavoritoRepository repositorio;
    private final PokeApiAdapter pokeApiAdapter;

    public FavoritoService(
            PokemonFavoritoRepository repositorio,
            PokeApiAdapter pokeApiAdapter) {

        this.repositorio = repositorio;
        this.pokeApiAdapter = pokeApiAdapter;
    }

    public List<PokemonFavorito> listarFavoritos() {
        return repositorio.findAll();
    }

    public PokemonFavorito guardarFavorito(PokemonFavorito pokemon) {

        if (pokemon == null || pokemon.getNumero() <= 0) {
            throw new IllegalArgumentException(
                "Los datos del Pokemon no son validos."
            );
        }

        if (repositorio.existsByNumero(pokemon.getNumero())) {
            throw new IllegalArgumentException(
                "Este Pokemon ya esta en tus favoritos."
            );
        }

        return repositorio.save(pokemon);
    }

    public void eliminarFavorito(String id) {
        repositorio.deleteById(id);
    }

    public PokemonFavorito guardarDesdePokeApi(String consulta) {

        Map<String, Object> datos =
                pokeApiAdapter.buscarPokemon(consulta);

        if (datos == null || datos.get("id") == null) {
            throw new IllegalArgumentException(
                "No se encontraron datos del Pokemon."
            );
        }

        String nombre = (String) datos.get("name");
        int numero = ((Number) datos.get("id")).intValue();

        if (repositorio.existsByNumero(numero)) {
            throw new IllegalArgumentException(
                "Este Pokemon ya esta en tus favoritos."
            );
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> sprites =
                (Map<String, Object>) datos.get("sprites");

        String imagen = sprites != null
                ? (String) sprites.get("front_default")
                : null;

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> tipos =
                (List<Map<String, Object>>) datos.get("types");

        String tipo = "";

        if (tipos != null && !tipos.isEmpty()) {

            @SuppressWarnings("unchecked")
            Map<String, Object> primerTipo =
                    (Map<String, Object>) tipos.get(0).get("type");

            if (primerTipo != null) {
                tipo = (String) primerTipo.get("name");
            }
        }

        PokemonFavorito favorito = new PokemonFavorito(
                null,
                nombre,
                numero,
                imagen,
                tipo
        );

        return guardarFavorito(favorito);
    }
}