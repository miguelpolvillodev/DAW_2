package com.ejemplo.vehiculos.controller.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.vehiculos.dto.VehiculoResponseDto;
import com.ejemplo.vehiculos.entity.Vehiculo;
import com.ejemplo.vehiculos.service.VehiculoService;

@RequestMapping("/api/vehiculos")
@RestController
public class VehiculoRestController {

	@Autowired
	private final VehiculoService vehiculoService;

	private VehiculoResponseDto aDto(Vehiculo v) {
		return new VehiculoResponseDto(v.getId(), v.getMarca(), v.getModelo(), v.getMatricula());

	}

	@GetMapping
	public List<VehiculoResponseDto> listar() {
		return vehiculoService.listaVehiculos().stream().map(this::aDto).toList();
	}

	@GetMapping("/{id}")
	public VehiculoResponseDto obtener(@PathVariable long id) {
		return aDto(vehiculoService.buscaPorId(id));
	}

}
