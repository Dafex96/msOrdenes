package cl.duoc.msOrdenes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MecanicoDTO {

    private Integer id;
    private String nombre;
    private String especialidad;
    
}
