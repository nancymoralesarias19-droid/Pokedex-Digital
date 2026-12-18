package com.pokedex.controller;

import java.util.Map;

import com.pokedex.service.PokeApiAdapter;
import com.pokedex.service.HistorialService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@Controller
public class InicioController {

    private final PokeApiAdapter pokeApiAdapter;
    private final HistorialService historialService;

    public InicioController(
            PokeApiAdapter pokeApiAdapter,
            HistorialService historialService) {

        this.pokeApiAdapter = pokeApiAdapter;
        this.historialService = historialService;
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

            if (datos == null) {
                model.addAttribute(
                    "error",
                    "No se recibieron datos del Pokémon."
                );
                return "index";
            }

            String nombre = (String) datos.get("name");
            int numero = ((Number) datos.get("id")).intValue();

            @SuppressWarnings("unchecked")
            Map<String, Object> sprites =
                    (Map<String, Object>) datos.get("sprites");

            String imagen = sprites != null
                    ? (String) sprites.get("front_default")
                    : null;

            model.addAttribute("nombre", nombre);
            model.addAttribute("numero", numero);
            model.addAttribute("imagen", imagen);
            model.addAttribute("tipos", datos.get("types"));
            model.addAttribute("estadisticas", datos.get("stats"));

            historialService.registrarConsulta(
                    nombre,
                    numero,
                    imagen
            );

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
                "No se pudo conectar con PokéAPI."
            );
        }

        return "index";
    }
}