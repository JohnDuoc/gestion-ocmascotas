package cl.duoc.gestion_ocmascotas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

import cl.duoc.gestion_ocmascotas.dto.CrearOrdenRequestDTO;
import cl.duoc.gestion_ocmascotas.dto.OrdenResponseDTO;
import cl.duoc.gestion_ocmascotas.service.OrdenService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/ordenes")
public class ordencompraController {

    private final OrdenService service;

	public ordencompraController(OrdenService service) {

		this.service = service;
	}
    @GetMapping
	public ResponseEntity<List<OrdenResponseDTO>> obtenerTodas() {

		return ResponseEntity.ok(service.obtenerTodas());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> obtenerPorId(@PathVariable String id) {

		OrdenResponseDTO orden = service.obtenerPorId(id);

		if (orden == null) {

			return ResponseEntity.status(404).body("No se encontró la orden con id: " + id);
		}

		return ResponseEntity.ok(orden);
	}

	@PostMapping
	public ResponseEntity<?> crear(@Valid @RequestBody CrearOrdenRequestDTO request) {

		OrdenResponseDTO creada = service.crear(request);

		return ResponseEntity.ok(creada);
	}

	
	
	
}
