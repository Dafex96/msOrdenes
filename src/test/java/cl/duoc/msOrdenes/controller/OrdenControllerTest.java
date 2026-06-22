package cl.duoc.msOrdenes.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;  
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import cl.duoc.msOrdenes.dto.OrdenDTO;
import cl.duoc.msOrdenes.model.Orden;
import cl.duoc.msOrdenes.model.Trabajo;
import cl.duoc.msOrdenes.service.OrdenService;

@WebMvcTest(OrdenController.class)
public class OrdenControllerTest {

    @Autowired
    private MockMvc llamadaFalsa;

    @MockitoBean
    private OrdenService ordenService;

    private Orden ordenEjemplo;
    private OrdenDTO ordenDTOEjemplo;
    private Trabajo trabajoEjemplo;

    @BeforeEach
    void setUp() {
        ordenEjemplo = new Orden();
        ordenEjemplo.setId(1);
        ordenEjemplo.setObservaciones("Cambio de aceite y filtros");
        ordenEjemplo.setClienteId(10);
        ordenEjemplo.setVehiculoId(20);

        ordenDTOEjemplo = new OrdenDTO();
        ordenDTOEjemplo.setDescripcion("Cambio de aceite y filtros");

        trabajoEjemplo = new Trabajo();
        trabajoEjemplo.setId(1);
        trabajoEjemplo.setDescripcion("Alineación y balanceo");
    }

    @Test
    void listarOrdenes_retorna200() throws Exception {
        List<Orden> listaFalsa = new ArrayList<>();
        listaFalsa.add(ordenEjemplo);

        when(ordenService.listarOrdenes()).thenReturn(listaFalsa);

        llamadaFalsa.perform(get("/api/v1/ordenes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void listarOrdenes_retorna204() throws Exception {
        when(ordenService.listarOrdenes()).thenReturn(new ArrayList<>());
            
        llamadaFalsa.perform(get("/api/v1/ordenes"))
                .andExpect(status().isNoContent());
    }

    @Test
    void obtenerOrdenPorId_retorna200() throws Exception {
        when(ordenService.buscarOrdenPorId(1)).thenReturn(ordenEjemplo);

        llamadaFalsa.perform(get("/api/v1/ordenes/orden/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void obtenerOrdenPorId_retorna404() throws Exception {
        when(ordenService.buscarOrdenPorId(99)).thenThrow(new RuntimeException("Orden no encontrada"));

        llamadaFalsa.perform(get("/api/v1/ordenes/orden/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void obtenerOrdenDTOPorId_retorna200() throws Exception {
        when(ordenService.mostrarDetalleOrden(1)).thenReturn(ordenDTOEjemplo);

        llamadaFalsa.perform(get("/api/v1/ordenes/dto/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.descripcion").value("Cambio de aceite y filtros"));
    }

    @Test
    void obtenerOrdenDTOPorId_retorna404() throws Exception {
        when(ordenService.mostrarDetalleOrden(99)).thenThrow(new RuntimeException("Orden no encontrada"));

        llamadaFalsa.perform(get("/api/v1/ordenes/dto/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void mostrarDetalleOrden_retorna200() throws Exception {
        when(ordenService.mostrarDetalleOrden(1)).thenReturn(ordenDTOEjemplo);

        llamadaFalsa.perform(get("/api/v1/ordenes/detalle/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.descripcion").value("Cambio de aceite y filtros"));
    }

    @Test
    void mostrarDetalleOrden_retorna404() throws Exception {
        when(ordenService.mostrarDetalleOrden(99)).thenThrow(new RuntimeException("Orden no encontrada"));

        llamadaFalsa.perform(get("/api/v1/ordenes/detalle/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void obtenerTrabajoPorId_retorna200() throws Exception {
        when(ordenService.buscarTrabajoPorId(1)).thenReturn(trabajoEjemplo);

        llamadaFalsa.perform(get("/api/v1/ordenes/trabajo/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.descripcion").value("Alineación y balanceo"));
    }

    @Test
    void obtenerTrabajoPorId_retorna404() throws Exception {
        when(ordenService.buscarTrabajoPorId(99)).thenThrow(new RuntimeException("Trabajo no encontrado"));

        llamadaFalsa.perform(get("/api/v1/ordenes/trabajo/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void obtenerOrdenesPorClienteId_retorna200() throws Exception {
        when(ordenService.buscarOrdenesPorClienteId(10)).thenReturn(ordenEjemplo);

        llamadaFalsa.perform(get("/api/v1/ordenes/cliente/10"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.clienteId").value(10));
    }

    @Test
    void obtenerOrdenesPorClienteId_retorna404() throws Exception {
        when(ordenService.buscarOrdenesPorClienteId(99)).thenThrow(new RuntimeException("Orden no encontrada"));

        llamadaFalsa.perform(get("/api/v1/ordenes/cliente/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void obtenerOrdenPorVehiculoId_retorna200() throws Exception {
        when(ordenService.buscarOrdenesPorVehiculoId(20)).thenReturn(ordenEjemplo);

        llamadaFalsa.perform(get("/api/v1/ordenes/vehiculo/20"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.vehiculoId").value(20));
    }

    @Test
    void obtenerOrdenPorVehiculoId_retorna404() throws Exception {
        when(ordenService.buscarOrdenesPorVehiculoId(99)).thenThrow(new RuntimeException("Orden no encontrada"));

        llamadaFalsa.perform(get("/api/v1/ordenes/vehiculo/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void guardarOrden_retorna200() throws Exception {
        when(ordenService.guardarOrden(any(Orden.class))).thenReturn(ordenEjemplo);

        String jsonBody = "{\"observaciones\":\"Cambio de aceite y filtros\",\"clienteId\":10,\"vehiculoId\":20}";

        llamadaFalsa.perform(post("/api/v1/ordenes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.observaciones").value("Cambio de aceite y filtros"));
    }

    @Test
    void actualizarOrden_retorna200() throws Exception {
        when(ordenService.actualizarOrden(any(Integer.class), any(Orden.class))).thenReturn(ordenEjemplo);

        String jsonBody = "{\"observaciones\":\"Cambio de aceite y filtros\"}";

        llamadaFalsa.perform(put("/api/v1/ordenes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.observaciones").value("Cambio de aceite y filtros"));
    }

    @Test
    void actualizarOrden_retorna404() throws Exception {
        when(ordenService.actualizarOrden(any(Integer.class), any(Orden.class)))
            .thenThrow(new RuntimeException("Orden no existe"));

        llamadaFalsa.perform(put("/api/v1/ordenes/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"observaciones\":\"No existo\"}"))
            .andExpect(status().isNotFound());
    }

    @Test
    void eliminarOrden_retorna204() throws Exception {
        doNothing().when(ordenService).eliminarOrden(1);

        llamadaFalsa.perform(delete("/api/v1/ordenes/1"))
            .andExpect(status().isNoContent());
    }

    @Test
    void eliminarOrden_retorna404() throws Exception {
        doThrow(new RuntimeException("Orden no existe")).when(ordenService).eliminarOrden(99);

        llamadaFalsa.perform(delete("/api/v1/ordenes/99"))
            .andExpect(status().isNotFound());
    }
}