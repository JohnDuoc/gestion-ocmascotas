package cl.duoc.gestion_ocmascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class OrdenResponseDTO {

    private String id;
	private String rutComprador;
    private String nombreComprador;	
	private String fechaEmision;
	private String nombreProducto;
    private int cantidad;
    private int precio;
    private double total;
	private String estado;

}
