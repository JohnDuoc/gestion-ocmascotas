package cl.duoc.gestion_ocmascotas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CrearOrdenRequestDTO {

    @NotBlank(message = "El nombre del comprador es obligatorio")
	private String nombreComprador;

	@NotBlank(message = "El Rut del comprador es obligatorio")
	private String rutComprador;

	@NotBlank(message = "La fecha es obligatoria")
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La fecha debe tener formato yyyy-MM-dd")
	private String fechaEmision;

    @NotBlank(message = "El producto es obligatorio")
	private String nombreProducto;

    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private int cantidad;    

	@Min(value = 1, message = "El total debe ser mayor a 0")
    private Double total;


	@NotBlank(message = "El estado es obligatorio")
	private String estado;


}
