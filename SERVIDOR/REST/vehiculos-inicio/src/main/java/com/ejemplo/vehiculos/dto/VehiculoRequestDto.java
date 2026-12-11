package com.ejemplo.vehiculos.dto;

import jakarta.validation.constraints.NotNull;

public record VehiculoRequestDto(
		String marca,
		String modelo,
		@NotNull(message = "La matricula no puede ser nula")
		String matricula) {

}
