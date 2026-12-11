package com.ejemplo.vehiculos.controller.api;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ejemplo.vehiculos.dto.VehiculoRequestDto;
import com.ejemplo.vehiculos.dto.VehiculoResponseDto;
import com.ejemplo.vehiculos.entity.Vehiculo;
import com.ejemplo.vehiculos.service.VehiculoService;

import jakarta.validation.Valid;


@RequestMapping("/api/vehiculos")
@RestController
public class VehiculoRestController {

	@Autowired
	private VehiculoService vehiculoService;

	private VehiculoResponseDto aDto(Vehiculo v) {
		return new VehiculoResponseDto(v.getId(), v.getMarca(), v.getModelo(), v.getMatricula());

	}

	// TODOS LOS COCHES
	@GetMapping
	public ResponseEntity<List<VehiculoResponseDto>> listar() {
		List<VehiculoResponseDto> dtos = vehiculoService.listaVehiculos()
				.stream()
				.map(this::aDto)
				.toList();
		return ResponseEntity.ok(dtos);
	}

	// UN SOLO COCHE
	@GetMapping("/{id}")
	public ResponseEntity<VehiculoResponseDto> obtener(@PathVariable long id) {
		VehiculoResponseDto vehiculoDto = aDto(vehiculoService.buscaPorId(id));
		return ResponseEntity.ok(vehiculoDto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable long id){
		vehiculoService.buscaPorId(id); //Por si no hay que falle aqui
		vehiculoService.borra(id);
		return ResponseEntity.noContent().build();
	}

	@PostMapping
	public ResponseEntity<VehiculoResponseDto> crear(@Valid @RequestBody VehiculoRequestDto dto){
		Vehiculo nuevo = Vehiculo.builder()
				.modelo(dto.modelo())
				.marca(dto.marca())
				.matricula(dto.matricula())
				.build();
		Vehiculo guardado = vehiculoService.guarda(nuevo); // la bbdd le asigna el id
		
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(guardado.getId())
				.toUri();
		
		return ResponseEntity.created(location).body(aDto(guardado));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<VehiculoResponseDto> actualizar(@PathVariable long id, @RequestBody VehiculoRequestDto dto){
		Vehiculo existente = vehiculoService.buscaPorId(id);
		
		existente.setMarca(dto.marca());
		existente.setModelo(dto.modelo());
		existente.setMatricula(dto.matricula());
		
		return ResponseEntity.ok(aDto(vehiculoService.guarda(existente)));
	}
			
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


}
