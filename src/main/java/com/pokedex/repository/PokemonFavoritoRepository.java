package com.pokedex.repository;

import com.pokedex.model.PokemonFavorito;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PokemonFavoritoRepository
        extends MongoRepository<PokemonFavorito, String> {

    boolean existsByNumero(int numero);

}