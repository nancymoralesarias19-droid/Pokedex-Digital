package com.pokedex.strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.pokedex.model.PokemonFavorito;

public class OrdenPorNumeroStrategy implements OrdenFavoritosStrategy {

    @Override
    public List<PokemonFavorito> ordenar(
            List<PokemonFavorito> favoritos) {

        List<PokemonFavorito> ordenados = new ArrayList<>(favoritos);

        ordenados.sort(
            Comparator.comparingInt(PokemonFavorito::getNumero)
        );

        return ordenados;
    }
}