package com.ejemplo.serviciosrest.controller.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import com.ejemplo.serviciosrest.dto.AsteroidesDto;


@RequestMapping("/api/externo")
@RestController
public class ExternoRestController {

	private final RestClient nasa = RestClient.create("https://api.nasa.gov");

	// La clave de la NASA está en application.properties, no escrita aquí.
	@Value("${nasa.clave}")
	private String claveNasa;

	// Una API con clave: la misma petición, y la clave viaja como un parámetro más.
	@GetMapping("/asteroides/{fecha}")
	public AsteroidesDto asteroides(@PathVariable String fecha) {
	    return nasa.get()
	            .uri("/neo/rest/v1/feed?start_date={fecha}&end_date={fecha}&api_key={clave}", fecha, fecha, claveNasa)
	            .retrieve()
	            .body(AsteroidesDto.class);
	}
}
