package cl.duoc.msOrdenes.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ordenes")
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String observaciones;

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    private Date fechaOrden;

    @Column(nullable = false)
    private Integer clienteId;

    @Column(nullable = false)
    private String patente;

    @OneToMany(mappedBy = "ordenTrabajo", cascade = CascadeType.ALL)
    private List<Trabajo> trabajos = new ArrayList<>();
}
