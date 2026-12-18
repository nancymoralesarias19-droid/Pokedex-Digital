package com.pokedex.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class ConsultaAleatoriaService {

    private final RestClient cliente = RestClient.create();
    private final PokeApiAdapter pokeApiAdapter;

    private static final Set<String> TIPOS_VALIDOS = Set.of(
        "normal", "fire", "water", "electric", "grass",
        "ice", "fighting", "poison", "ground", "flying",
        "psychic", "bug", "rock", "ghost", "dragon",
        "dark", "steel", "fairy"
    );

    public ConsultaAleatoriaService(PokeApiAdapter pokeApiAdapter) {
        this.pokeApiAdapter = pokeApiAdapter;
    }

    public record PokemonTarjeta(
        int numero,
        String nombre,
        String imagen,
        List<String> tipos
    ) {}

    @SuppressWarnings("unchecked")
    public List<PokemonTarjeta> obtenerAleatorios(String tipo) {

        if (tipo == null || !TIPOS_VALIDOS.contains(tipo)) {
            throw new IllegalArgumentException(
                "Selecciona un tipo de Pokémon válido."
            );
        }

        Map<String, Object> respuesta = cliente.get()
            .uri("https://pokeapi.co/api/v2/type/{tipo}", tipo)
            .retrieve()
            .body(Map.class);

        if (respuesta == null) {
            throw new IllegalStateException(
                "No se recibieron datos del tipo seleccionado."
            );
        }

        List<Map<String, Object>> candidatos =
            (List<Map<String, Object>>) respuesta.get("pokemon");

        if (candidatos == null || candidatos.isEmpty()) {
            return List.of();
        }

        List<Map<String, Object>> mezclados =
            new ArrayList<>(candidatos);

        Collections.shuffle(mezclados);

        List<PokemonTarjeta> resultado = new ArrayList<>();
        Set<Integer> numerosUsados = new HashSet<>();

        for (Map<String, Object> elemento : mezclados) {

            if (resultado.size() == 10) {
                break;
            }

            try {
                Map<String, Object> referencia =
                    (Map<String, Object>) elemento.get("pokemon");

                if (referencia == null) {
                    continue;
                }

                String nombre =
                    (String) referencia.get("name");

                Map<String, Object> datos =
                    pokeApiAdapter.buscarPokemon(nombre);

                if (datos == null || datos.get("id") == null) {
                    continue;
                }

                int numero = ((Number) datos.get("id")).intValue();

                if (!numerosUsados.add(numero)) {
                    continue;
                }

                Map<String, Object> sprites =
                    (Map<String, Object>) datos.get("sprites");

                String imagen = sprites == null
                    ? null
                    : (String) sprites.get("front_default");

                List<Map<String, Object>> tiposDatos =
                    (List<Map<String, Object>>) datos.get("types");

                List<String> tipos = new ArrayList<>();

                if (tiposDatos != null) {
                    for (Map<String, Object> tipoDato : tiposDatos) {
                        Map<String, Object> tipoInfo =
                            (Map<String, Object>) tipoDato.get("type");

                        if (tipoInfo != null) {
                            tipos.add((String) tipoInfo.get("name"));
                        }
                    }
                }

                resultado.add(
                    new PokemonTarjeta(numero, nombre, imagen, tipos)
                );

            } catch (RestClientException | IllegalArgumentException ex) {
                // Ignorar un resultado no disponible y continuar.
            }
        }

        return resultado;
    }
}