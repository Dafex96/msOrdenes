package cl.duoc.msOrdenes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una ordenDTO en el sistema")
public class OrdenDTO {

    @Schema(description = "Fecha de la orden")
    private String fecha;

    @Schema(description = "Descripción de la orden")
    private String descripcion;

    @Schema(description = "Vehículo asociado a la orden")
    private VehiculoDTO vehiculo;

    @Schema(description = "Mecánico asignado a la orden")
    private MecanicoDTO mecanico;

    @Schema(description = "Cliente asociado a la orden")
    private ClienteDTO cliente;

}
