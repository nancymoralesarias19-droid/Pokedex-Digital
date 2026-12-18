package com.pokedex.controller;

import com.pokedex.service.ConsultaAleatoriaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;

@Controller
public class ConsultaAleatoriaController {

    private final ConsultaAleatoriaService consultaService;

    public ConsultaAleatoriaController(
            ConsultaAleatoriaService consultaService) {
        this.consultaService = consultaService;
    }

    @GetMapping("/aleatorios")
    public String mostrarAleatorios(
            @RequestParam(
                name = "tipo",
                defaultValue = ""
            ) String tipo,
            Model model) {

        model.addAttribute("tipoSeleccionado", tipo);

        if (tipo.isBlank()) {
            return "aleatorios";
        }

        try {
            var pokemon =
                consultaService.obtenerAleatorios(tipo);

            model.addAttribute("pokemon", pokemon);

            if (pokemon.isEmpty()) {
                model.addAttribute(
                    "mensaje",
                    "No se encontraron Pokémon de ese tipo."
                );
            } else if (pokemon.size() < 10) {
                model.addAttribute(
                    "mensaje",
                    "Se encontraron menos de 10 Pokémon disponibles."
                );
            }

        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());

        } catch (RestClientException ex) {
            model.addAttribute(
                "error",
                "No se pudo consultar PokeAPI. Inténtalo nuevamente."
            );

        } catch (IllegalStateException ex) {
            model.addAttribute("error", ex.getMessage());
        }

        return "aleatorios";
    }
}