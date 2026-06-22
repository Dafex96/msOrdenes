package cl.duoc.msOrdenes.model;

import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ordenes")
@Schema(description = "Entidad que representa una orden de trabajo en el sistema de Taller Mecanico")
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único de la orden", example = "1")
    private Integer id;

    @Column(nullable = false)
    @Schema(description = "Observaciones sobre la orden", example = "El vehículo presenta problemas con el motor")
    private String observaciones;

    @Column(nullable = false)
    @Schema(description = "Estado de la orden", example = "Pendiente")
    private String estado;

    @Column(nullable = false)
    @Schema(description = "Fecha de creación de la orden", example = "2023-01-01")
    private Date fechaOrden;

    @Column(nullable = false)
    @Schema(description = "Identificador del mecánico asignado", example = "1")
    private Integer mecanicoId;

    @Column(nullable = false)
    @Schema(description = "Identificador del vehículo asociado a la orden", example = "1")
    private Integer vehiculoId;

    @Column(nullable = false)
    @Schema(description = "Identificador del cliente asociado a la orden", example = "1")
    private Integer clienteId;

    @ManyToOne
    @JoinColumn(name = "trabajo_id", nullable = false)
    @Schema(description = "Trabajo asociado a la orden")
    private Trabajo trabajo;
}
