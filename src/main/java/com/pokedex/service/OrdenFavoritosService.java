package com.pokedex.service;

import java.util.List;

import com.pokedex.model.PokemonFavorito;
import com.pokedex.strategy.OrdenFavoritosStrategy;
import com.pokedex.strategy.OrdenPorNombreStrategy;
import com.pokedex.strategy.OrdenPorNumeroStrategy;

import org.springframework.stereotype.Service;

@Service
public class OrdenFavoritosService {

    public List<PokemonFavorito> ordenarFavoritos(
            List<PokemonFavorito> favoritos,
            String orden) {

        OrdenFavoritosStrategy estrategia;

        if ("nombre".equalsIgnoreCase(orden)) {

            estrategia = new OrdenPorNombreStrategy();

        } else {

            estrategia = new OrdenPorNumeroStrategy();

        }

        return estrategia.ordenar(favoritos);
    }
}