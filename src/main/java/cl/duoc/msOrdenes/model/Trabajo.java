package cl.duoc.msOrdenes.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "trabajos")
@Schema(description = "Entidad que representa un trabajo que se puede realizar en el sistema de Taller Mecanico")
public class Trabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del trabajo", example = "1")
    private Integer id;

    @Column(nullable = false)
    @Schema(description = "Descripción del trabajo", example = "Reparación de motor")
    private String descripcion;

    @Column(nullable = false)
    @Schema(description = "Precio del trabajo", example = "100000")
    private Integer precio;
}
