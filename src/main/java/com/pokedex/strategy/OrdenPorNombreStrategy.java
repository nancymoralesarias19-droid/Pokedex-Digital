package com.pokedex.strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.pokedex.model.PokemonFavorito;

public class OrdenPorNombreStrategy implements OrdenFavoritosStrategy {

    @Override
    public List<PokemonFavorito> ordenar(
            List<PokemonFavorito> favoritos) {

        List<PokemonFavorito> ordenados = new ArrayList<>(favoritos);

        ordenados.sort(
            Comparator.comparing(
                PokemonFavorito::getNombre,
                String.CASE_INSENSITIVE_ORDER
            )
        );

        return ordenados;
    }
}