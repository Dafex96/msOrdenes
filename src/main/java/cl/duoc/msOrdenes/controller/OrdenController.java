package cl.duoc.msOrdenes.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import cl.duoc.msOrdenes.dto.OrdenDTO;
import cl.duoc.msOrdenes.model.Orden;
import cl.duoc.msOrdenes.model.Trabajo;
import cl.duoc.msOrdenes.service.OrdenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/v1/ordenes")
@Tag(name = "Órdenes", description = "Operaciones relacionadas con las órdenes")
public class OrdenController {

    @Autowired
    private OrdenService service;

    @GetMapping
    @Operation(
        summary = "Listar todas las órdenes",
        description = "Retorna una lista de todas las órdenes registradas en la base de datos"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Hay órdenes registradas"),
        @ApiResponse(responseCode = "204", description = "No hay órdenes registradas")
    })
    public ResponseEntity<List<Orden>> listarOrdenes(){

        List<Orden> listaOrdenes = service.listarOrdenes();
        if (listaOrdenes.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(listaOrdenes);
        }
    }

    @GetMapping("/orden/{id}")
    @Operation(
        summary = "Obtener una orden por su ID",
        description = "Retorna los detalles de una orden específica según su ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Orden encontrada"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<Orden> obtenerOrdenPorId(@PathVariable Integer id){
        try {
            Orden orden = service.buscarOrdenPorId(id);
            return ResponseEntity.ok(orden);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/dto/{id}")
    @Operation(
        summary = "Obtener una orden en formato DTO por su ID",
        description = "Retorna los detalles de una orden específica en formato DTO según su ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Orden encontrada"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<OrdenDTO> obtenerOrdenDTOPorId(@PathVariable Integer id){
        try {
            OrdenDTO ordenDTO = service.mostrarDetalleOrden(id);
            return ResponseEntity.ok(ordenDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/trabajo/{id}")
    @Operation(
        summary = "Obtener un trabajo por su ID",
        description = "Retorna los detalles de un trabajo específico según su ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Trabajo encontrado"),
        @ApiResponse(responseCode = "404", description = "Trabajo no encontrado")
    })
    public ResponseEntity<Trabajo> obtenerTrabajoPorId(@PathVariable Integer id){
        try {
            Trabajo trabajo = service.buscarTrabajoPorId(id);
            return ResponseEntity.ok(trabajo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/cliente/{id}")
    @Operation(
        summary = "Obtener una orden por el ID del cliente",
        description = "Retorna los detalles de una orden específica según el ID del cliente asociado"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Orden encontrada"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<Orden> obtenerOrdenesPorClienteId(@PathVariable Integer id){
        try {
            Orden orden = service.buscarOrdenesPorClienteId(id);
            return ResponseEntity.ok(orden);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/vehiculo/{id}")
    @Operation(
        summary = "Obtener una orden por el ID del vehículo",
        description = "Retorna los detalles de una orden específica según el ID del vehículo asociado"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Orden encontrada"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<Orden> obtenerOrdenPorVehiculoId(@PathVariable Integer id){
        try {
            Orden orden = service.buscarOrdenesPorVehiculoId(id);
            return ResponseEntity.ok(orden);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(
        summary = "Crear una nueva orden",
        description = "Crea una nueva orden con los datos proporcionados"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Orden creada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Solicitud inválida")
    })
    public ResponseEntity<Orden> guardarOrden(@RequestBody Orden orden){
        Orden nuevaOrden = service.guardarOrden(orden);
        return ResponseEntity.ok(nuevaOrden);
    }
    
    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar una orden existente",
        description = "Actualiza los datos de una orden específica según su ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Orden actualizada"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<Orden> actualizarOrden(@PathVariable Integer id, @RequestBody Orden orden){
        try {
            Orden ordenActualizada = service.actualizarOrden(id, orden);
            return ResponseEntity.ok(ordenActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar una orden",
        description = "Elimina una orden específica según su ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Orden eliminada"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<Void> eliminarOrden(@PathVariable Integer id){
        try {
            service.eliminarOrden(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/detalle/{id}")
    @Operation(
        summary = "Mostrar detalles de una orden",
        description = "Retorna los detalles de una orden específica según su ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Detalles de la orden encontrados"),
        @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    public ResponseEntity<OrdenDTO> mostrarDetalleOrden(@PathVariable Integer id) {
        try {
            OrdenDTO ordenDTO = service.mostrarDetalleOrden(id);
            return ResponseEntity.ok(ordenDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
