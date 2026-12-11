package com.ejemplo.serviciosrest.controller.api;

import java.net.URI;
import java.util.List;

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

import com.ejemplo.serviciosrest.dto.ClienteRequestDto;
import com.ejemplo.serviciosrest.dto.ClienteResponseDto;
import com.ejemplo.serviciosrest.entity.Cliente;
import com.ejemplo.serviciosrest.service.ClienteService;

import jakarta.validation.Valid;

@RequestMapping("/api/clientes")
@RestController
public class ClienteRestController {

	private final ClienteService clienteService;

	ClienteRestController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}

	private ClienteResponseDto aDto(Cliente c) {
		return new ClienteResponseDto(c.getId(), c.getNombre(), c.getEmail(), c.getTelefono());
	}

	@GetMapping
	public ResponseEntity<List<ClienteResponseDto>> listar() {
		List<ClienteResponseDto> dtos = clienteService.listaClientes().stream().map(this::aDto).toList();

		return ResponseEntity.ok(dtos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ClienteResponseDto> obtener(@PathVariable Long id) {
		ClienteResponseDto clienteDto = aDto(clienteService.buscaPorId(id));

		return ResponseEntity.ok(clienteDto);
	}

	@DeleteMapping("/borrar/{id}")
	public ResponseEntity<Void> borrarPorId(@PathVariable Long id) {
		clienteService.buscaPorId(id);
		clienteService.borra(id);
		return ResponseEntity.noContent().build();

	}
	
	@PostMapping
	public ResponseEntity<ClienteResponseDto> crear(@Valid @RequestBody ClienteRequestDto dto) {
		
		Cliente nuevo = Cliente.builder()
				.nombre(dto.nombre())
				.email(dto.email())
				.telefono(dto.telefono())
				.build();
		
		Cliente guardado = clienteService.guarda(nuevo);
		
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(guardado.getId())
				.toUri();
		
		
		return ResponseEntity.created(null).body(aDto(guardado));
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ClienteResponseDto> actualizar(@PathVariable long id,@RequestBody ClienteRequestDto dto){
		
		Cliente existente = clienteService.buscaPorId(id);
		
		existente.setNombre(dto.nombre());
		existente.setEmail(dto.email());
		existente.setTelefono(dto.telefono());
		
		
		return ResponseEntity.ok(aDto(clienteService.guarda(existente)));
	}
}
