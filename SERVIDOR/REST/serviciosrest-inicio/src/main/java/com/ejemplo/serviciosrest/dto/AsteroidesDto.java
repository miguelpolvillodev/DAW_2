package com.ejemplo.serviciosrest.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

//Cuántos asteroides pasan cerca de la Tierra un día. En el JSON de la NASA el dato se llama «element_count».
public record AsteroidesDto(@JsonAlias("element_count") int cuantos) {
}