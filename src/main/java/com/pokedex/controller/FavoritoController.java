package com.pokedex.controller;

import com.pokedex.model.PokemonFavorito;
import com.pokedex.service.FavoritoService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/favoritos")
public class FavoritoController {

    private final FavoritoService favoritoService;

    public FavoritoController(FavoritoService favoritoService) {
        this.favoritoService = favoritoService;
    }

    @GetMapping
    public List<PokemonFavorito> listarFavoritos() {
        return favoritoService.listarFavoritos();
    }

    @PostMapping
    public PokemonFavorito guardarFavorito(
            @RequestBody PokemonFavorito pokemon) {
        return favoritoService.guardarFavorito(pokemon);
    }

    @DeleteMapping("/{id}")
    public void eliminarFavorito(@PathVariable String id) {
        favoritoService.eliminarFavorito(id);
    }
}