package com.pokedex.service;

import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PokeApiAdapter {

    private final RestClient cliente = RestClient.create();

    public Map<String, Object> buscarPokemon(String pokemon) {

        String consulta = pokemon.trim().toLowerCase(Locale.ROOT);

        if (!consulta.matches("[a-z0-9-]{1,50}")) {
            throw new IllegalArgumentException(
                "Escribe un nombre o número válido de Pokémon."
            );
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> datos = cliente.get()
            .uri("https://pokeapi.co/api/v2/pokemon/{nombre}", consulta)
            .retrieve()
            .body(Map.class);

        return datos;
    }
}