package com.pokedex.service;

import java.util.List;

import com.pokedex.model.HistorialConsulta;
import com.pokedex.repository.HistorialConsultaRepository;

import org.springframework.stereotype.Service;

@Service
public class HistorialService {

    private final HistorialConsultaRepository repositorio;

    public HistorialService(
            HistorialConsultaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void registrarConsulta(
            String nombre,
            int numero,
            String imagen) {

        HistorialConsulta consulta =
                new HistorialConsulta(nombre, numero, imagen);

        repositorio.save(consulta);
    }

    public List<HistorialConsulta> obtenerHistorial() {
        return repositorio.findTop20ByOrderByFechaConsultaDesc();
    }

    public long contarConsultas() {
        return repositorio.count();
    }
}