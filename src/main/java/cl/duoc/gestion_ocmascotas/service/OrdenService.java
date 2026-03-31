package cl.duoc.gestion_ocmascotas.service;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

import cl.duoc.gestion_ocmascotas.dto.CrearOrdenRequestDTO;
import cl.duoc.gestion_ocmascotas.dto.OrdenResponseDTO;

@Service
public class OrdenService {
    
	private final List<OrdenResponseDTO> orden = new ArrayList<>();

	public OrdenService() {

		orden.add(OrdenResponseDTO.builder().id("1").rutComprador("17929853-3").nombreComprador("Juan Soto").fechaEmision("2026-03-27").nombreProducto("Bolsas para Feca Rosa/Verde").estado("PENDIENTE").build());

		orden.add(OrdenResponseDTO.builder().id("2").rutComprador("13999823-8").nombreComprador("Edith Rojas").fechaEmision("2026-03-28").nombreProducto("Cepillo Sacapelos").estado("ACTIVA").build());

		orden.add(OrdenResponseDTO.builder().id("3").rutComprador("12345765-8").nombreComprador("David Bravo").fechaEmision("2026-03-30").nombreProducto("Juguete Varilla con Figuras 40cm").estado("CANCELADA").build());
	}

	public List<OrdenResponseDTO> obtenerTodas() {

		return orden;
	}

	public OrdenResponseDTO obtenerPorId(String id) {

		for (OrdenResponseDTO orden : orden) {

			if (orden.getId().equals(id)) {

				return orden;
			}
		}
		return null;
	}

	public OrdenResponseDTO crear(CrearOrdenRequestDTO request) {

		OrdenResponseDTO nuevaOrden = OrdenResponseDTO.builder().id(UUID.randomUUID().toString())
				.nombreComprador(request.getNombreComprador()).fechaEmision(request.getFechaEmision())
				.estado(request.getEstado()).estado("ACTIVA").build();

		orden.add(nuevaOrden);
		return nuevaOrden;
	}

}
