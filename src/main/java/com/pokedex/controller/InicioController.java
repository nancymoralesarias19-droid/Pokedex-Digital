package com.pokedex.controller;

import java.util.Map;

import com.pokedex.service.PokeApiAdapter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@Controller
public class InicioController {

    private final PokeApiAdapter pokeApiAdapter;

    public InicioController(PokeApiAdapter pokeApiAdapter) {
        this.pokeApiAdapter = pokeApiAdapter;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/buscar")
    public String buscar(
            @RequestParam(name = "pokemon", defaultValue = "") String pokemon,
            Model model) {

        model.addAttribute("consulta", pokemon.trim());

        try {
            Map<String, Object> datos =
                    pokeApiAdapter.buscarPokemon(pokemon);

            if (datos != null) {

                model.addAttribute("nombre", datos.get("name"));
                model.addAttribute("numero", datos.get("id"));

                @SuppressWarnings("unchecked")
                Map<String, Object> sprites =
                        (Map<String, Object>) datos.get("sprites");

                if (sprites != null) {
                    model.addAttribute(
                            "imagen",
                            sprites.get("front_default")
                    );
                }

                model.addAttribute("tipos", datos.get("types"));
                model.addAttribute(
                        "estadisticas",
                        datos.get("stats")
                );

            } else {
                model.addAttribute(
                        "error",
                        "No se recibieron datos del Pokémon."
                );
            }

        } catch (IllegalArgumentException ex) {

            model.addAttribute("error", ex.getMessage());

        } catch (RestClientResponseException ex) {

            model.addAttribute(
                    "error",
                    ex.getStatusCode().value() == 404
                            ? "No encontramos ese Pokémon."
                            : "Error al consultar PokéAPI."
            );

        } catch (RestClientException ex) {

            model.addAttribute(
                    "error",
                    "No se pudo conectar con PokéAPI. Revisa Internet."
            );
        }

        return "index";
    }
}