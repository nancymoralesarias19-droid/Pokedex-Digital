package com.pokedex.controller;

import java.util.List;

import com.pokedex.model.PokemonFavorito;
import com.pokedex.service.FavoritoService;
import com.pokedex.service.OrdenFavoritosService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FavoritosPaginaController {

    private final FavoritoService favoritoService;
    private final OrdenFavoritosService ordenFavoritosService;

    public FavoritosPaginaController(
            FavoritoService favoritoService,
            OrdenFavoritosService ordenFavoritosService) {

        this.favoritoService = favoritoService;
        this.ordenFavoritosService = ordenFavoritosService;
    }

    @GetMapping("/mis-favoritos")
    public String mostrarFavoritos(
            @RequestParam(
                name = "orden",
                defaultValue = "numero"
            ) String orden,
            Model model) {

        List<PokemonFavorito> favoritos =
                favoritoService.listarFavoritos();

        List<PokemonFavorito> ordenados =
                ordenFavoritosService.ordenarFavoritos(
                    favoritos,
                    orden
                );

        model.addAttribute("favoritos", ordenados);

        model.addAttribute("orden", orden);

        return "favoritos";
    }
}
