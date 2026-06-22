package cl.duoc.msOrdenes.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.joda.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.msOrdenes.client.ClienteClient;
import cl.duoc.msOrdenes.client.MecanicoClient;
import cl.duoc.msOrdenes.client.VehiculoClient;
import cl.duoc.msOrdenes.dto.ClienteDTO;
import cl.duoc.msOrdenes.dto.MecanicoDTO;
import cl.duoc.msOrdenes.dto.OrdenDTO;
import cl.duoc.msOrdenes.dto.VehiculoDTO;
import cl.duoc.msOrdenes.model.Orden;
import cl.duoc.msOrdenes.model.Trabajo;
import cl.duoc.msOrdenes.repository.OrdenRepository;
import cl.duoc.msOrdenes.repository.TrabajoRepository;

@ExtendWith(MockitoExtension.class)
public class OrdenServiceTest {

    @Mock
    private OrdenRepository repoOrden;

    @Mock
    private TrabajoRepository repoTrabajo;

    @Mock
    private VehiculoClient vehiculoClient;

    @Mock
    private MecanicoClient mecanicoClient;

    @Mock
    private ClienteClient clienteClient;

    @InjectMocks
    private OrdenService ordenService;

    private Orden ordenEjemplo;
    private Trabajo trabajoEjemplo;
    private VehiculoDTO vehiculoDTOEjemplo;
    private MecanicoDTO mecanicoDTOEjemplo;
    private ClienteDTO clienteDTOEjemplo;

    @BeforeEach
    void setup() {
        ordenEjemplo = new Orden();
        ordenEjemplo.setId(1);
        ordenEjemplo.setVehiculoId(10);
        ordenEjemplo.setMecanicoId(20);
        ordenEjemplo.setClienteId(30);
        ordenEjemplo.setObservaciones("Mantenimiento preventivo");
        ordenEjemplo.setEstado("En proceso");
        ordenEjemplo.setFechaOrden(LocalDate.now().toDate());

        trabajoEjemplo = new Trabajo();
        trabajoEjemplo.setId(1);
        trabajoEjemplo.setDescripcion("Cambio de aceite");

        vehiculoDTOEjemplo = new VehiculoDTO();
        vehiculoDTOEjemplo.setId(10);
        vehiculoDTOEjemplo.setPatente("ABC123");

        mecanicoDTOEjemplo = new MecanicoDTO();
        mecanicoDTOEjemplo.setId(20);
        mecanicoDTOEjemplo.setNombre("Juan Perez");

        clienteDTOEjemplo = new ClienteDTO();
        clienteDTOEjemplo.setId(30);
        clienteDTOEjemplo.setNombre("Carlos Tapia");
    }

    @Test
    void listarOrdenes_retornaLista() {
        List<Orden> listaFalsa = new ArrayList<>();
        listaFalsa.add(ordenEjemplo);
        when(repoOrden.findAll()).thenReturn(listaFalsa);
        
        List<Orden> resultado = ordenService.listarOrdenes();

        assertEquals(1, resultado.size());
        assertEquals("Mantenimiento preventivo", resultado.get(0).getObservaciones());
    }

    @Test
    void buscarOrdenPorId_encontrado() {
        when(repoOrden.findById(1)).thenReturn(Optional.of(ordenEjemplo));
        Orden resultado = ordenService.buscarOrdenPorId(1);
        assertEquals(1, resultado.getId());
    }

    @Test
    void buscarOrdenPorId_noEncontrado() {
        when(repoOrden.findById(99)).thenReturn(Optional.empty());
        RuntimeException error = assertThrows(RuntimeException.class, () -> ordenService.buscarOrdenPorId(99));
        assertEquals("Orden no encontrada", error.getMessage());
    }

    @Test
    void buscarTrabajoPorId_encontrado() {
        when(repoTrabajo.findById(1)).thenReturn(Optional.of(trabajoEjemplo));
        Trabajo resultado = ordenService.buscarTrabajoPorId(1);
        assertEquals("Cambio de aceite", resultado.getDescripcion());
    }

    @Test
    void buscarTrabajoPorId_noEncontrado() {
        when(repoTrabajo.findById(99)).thenReturn(Optional.empty());
        RuntimeException error = assertThrows(RuntimeException.class, () -> ordenService.buscarTrabajoPorId(99));
        assertEquals("Trabajo no encontrado", error.getMessage());
    }

    @Test
    void buscarOrdenesPorClienteId_encontrado() {
        when(repoOrden.findByClienteId(30)).thenReturn(Optional.of(ordenEjemplo));
        Orden resultado = ordenService.buscarOrdenesPorClienteId(30);
        assertEquals(30, resultado.getClienteId());
    }

    @Test
    void buscarOrdenesPorVehiculoId_encontrado() {
        when(repoOrden.findByVehiculoId(10)).thenReturn(Optional.of(ordenEjemplo));
        Orden resultado = ordenService.buscarOrdenesPorVehiculoId(10);
        assertEquals(10, resultado.getVehiculoId());
    }

    @Test
    void buscarTrabajosPorMecanicoId_encontrado() {
        when(repoOrden.findByMecanicoId(20)).thenReturn(Optional.of(ordenEjemplo));
        Orden resultado = ordenService.buscarTrabajosPorMecanicoId(20);
        assertEquals(20, resultado.getMecanicoId());
    }

    @Test
    void crearOrden_exitoso() {
        when(repoOrden.save(any(Orden.class))).thenReturn(ordenEjemplo);
        Orden resultado = ordenService.crearOrden(new Orden());
        assertEquals("Mantenimiento preventivo", resultado.getObservaciones());
    }

    @Test
    void guardarOrden_exitoso() {
        when(vehiculoClient.obtenerVehiculoPorId(10)).thenReturn(vehiculoDTOEjemplo);
        when(mecanicoClient.obtenerMecanicoPorId(20)).thenReturn(mecanicoDTOEjemplo);
        when(clienteClient.obtenerClientePorId(30)).thenReturn(clienteDTOEjemplo);
        when(repoOrden.save(any(Orden.class))).thenReturn(ordenEjemplo);

        Orden resultado = ordenService.guardarOrden(ordenEjemplo);
        assertNotNull(resultado);
        assertEquals("En proceso", resultado.getEstado());
    }

    @Test
    void guardarOrden_vehiculoNulo_LanzaExcepcion() {
        when(vehiculoClient.obtenerVehiculoPorId(10)).thenReturn(null);
        
        RuntimeException error = assertThrows(RuntimeException.class, () -> ordenService.guardarOrden(ordenEjemplo));
        assertEquals("Vehículo no encontrado", error.getMessage());
    }

    @Test
    void guardarOrden_mecanicoNulo_LanzaExcepcion() {
        when(vehiculoClient.obtenerVehiculoPorId(10)).thenReturn(vehiculoDTOEjemplo);
        when(mecanicoClient.obtenerMecanicoPorId(20)).thenReturn(null);
        
        RuntimeException error = assertThrows(RuntimeException.class, () -> ordenService.guardarOrden(ordenEjemplo));
        assertEquals("Mecánico no encontrado", error.getMessage());
    }

    @Test
    void guardarOrden_clienteNulo_LanzaExcepcion() {
        when(vehiculoClient.obtenerVehiculoPorId(10)).thenReturn(vehiculoDTOEjemplo);
        when(mecanicoClient.obtenerMecanicoPorId(20)).thenReturn(mecanicoDTOEjemplo);
        when(clienteClient.obtenerClientePorId(30)).thenReturn(null);
        
        RuntimeException error = assertThrows(RuntimeException.class, () -> ordenService.guardarOrden(ordenEjemplo));
        assertEquals("Cliente no encontrado", error.getMessage());
    }

    @Test
    void actualizarOrden_exitoso() {
        Orden ordenActualizada = new Orden();
        ordenActualizada.setObservaciones("Lista para entrega");
        ordenActualizada.setEstado("Finalizado");

        when(repoOrden.findById(1)).thenReturn(Optional.of(ordenEjemplo));
        when(repoOrden.save(any(Orden.class))).thenReturn(ordenEjemplo);

        Orden resultado = ordenService.actualizarOrden(1, ordenActualizada);

        assertEquals("Lista para entrega", resultado.getObservaciones());
        assertEquals("Finalizado", resultado.getEstado());
    }

    @Test
    void eliminarOrden_exitoso() {
        when(repoOrden.findById(1)).thenReturn(Optional.of(ordenEjemplo));
        
        ordenService.eliminarOrden(1);
        
        verify(repoOrden, times(1)).delete(ordenEjemplo);
    }

    @Test
    void mostrarDetalleOrden_exitoso() {
        when(repoOrden.findById(1)).thenReturn(Optional.of(ordenEjemplo));
        when(vehiculoClient.obtenerVehiculoPorId(10)).thenReturn(vehiculoDTOEjemplo);
        when(mecanicoClient.obtenerMecanicoPorId(20)).thenReturn(mecanicoDTOEjemplo);
        when(clienteClient.obtenerClientePorId(30)).thenReturn(clienteDTOEjemplo);

        OrdenDTO resultado = ordenService.mostrarDetalleOrden(1);

        assertNotNull(resultado);
        assertEquals("Mantenimiento preventivo", resultado.getDescripcion());
        assertNotNull(resultado.getVehiculo());
        assertEquals("ABC123", resultado.getVehiculo().getPatente());
        assertNotNull(resultado.getMecanico());
        assertNotNull(resultado.getCliente());
    }
}