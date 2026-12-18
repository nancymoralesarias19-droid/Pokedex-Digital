package com.pokedex.controller;

import com.pokedex.service.HistorialService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HistorialPaginaController {

    private final HistorialService historialService;

    public HistorialPaginaController(
            HistorialService historialService) {
        this.historialService = historialService;
    }

    @GetMapping("/historial")
    public String mostrarHistorial(Model model) {

        model.addAttribute(
            "consultas",
            historialService.obtenerHistorial()
        );

        model.addAttribute(
            "totalConsultas",
            historialService.contarConsultas()
        );

        return "historial";
    }
}