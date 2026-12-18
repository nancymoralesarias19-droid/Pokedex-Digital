package com.pokedex.controller;

import com.pokedex.service.FavoritoService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FavoritoWebController {

    private final FavoritoService favoritoService;

    public FavoritoWebController(FavoritoService favoritoService) {
        this.favoritoService = favoritoService;
    }

    @PostMapping("/favoritos/agregar")
    public String agregarFavorito(
            @RequestParam("pokemon") String pokemon,
            RedirectAttributes redirect) {

        try {
            favoritoService.guardarDesdePokeApi(pokemon);

            redirect.addFlashAttribute(
                "mensaje",
                "¡Pokémon agregado a favoritos!"
            );

        } catch (IllegalArgumentException ex) {

            redirect.addFlashAttribute("mensajeError", ex.getMessage());

        } catch (RestClientResponseException ex) {

            redirect.addFlashAttribute(
                "mensajeError",
                ex.getStatusCode().value() == 404
                    ? "No encontramos ese Pokémon."
                    : "Error al consultar PokéAPI."
            );

        } catch (RestClientException ex) {

            redirect.addFlashAttribute(
                "mensajeError",
                "No se pudo conectar con PokéAPI."
            );
        }

        redirect.addAttribute("pokemon", pokemon);
        return "redirect:/buscar";
    }
    @PostMapping("/favoritos/eliminar")
public String eliminarFavorito(
        @RequestParam("id") String id,
        RedirectAttributes redirect) {

    favoritoService.eliminarFavorito(id);

    redirect.addFlashAttribute(
        "mensaje",
        "Pokémon eliminado de favoritos."
    );

    return "redirect:/mis-favoritos";
}
}