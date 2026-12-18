package com.pokedex.strategy;

import java.util.List;
import com.pokedex.model.PokemonFavorito;

public interface OrdenFavoritosStrategy {

    List<PokemonFavorito> ordenar(
        List<PokemonFavorito> favoritos
    );

}