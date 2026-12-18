package com.pokedex.repository;

import java.util.List;

import com.pokedex.model.HistorialConsulta;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface HistorialConsultaRepository
        extends MongoRepository<HistorialConsulta, String> {

    List<HistorialConsulta> findTop20ByOrderByFechaConsultaDesc();

}