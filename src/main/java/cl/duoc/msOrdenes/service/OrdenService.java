package cl.duoc.msOrdenes.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.msOrdenes.model.Orden;
import cl.duoc.msOrdenes.model.Trabajo;
import cl.duoc.msOrdenes.repository.OrdenRepository;
import cl.duoc.msOrdenes.repository.TrabajoRepository;

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository repoOrden;

    @Autowired
    private TrabajoRepository repoTrabajo;

    public List<Orden> listarOrdenes() {
        return repoOrden.findAll();
    }

    public Orden buscarOrdenPorId(Integer id) {
        return repoOrden.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

    public Trabajo buscarTrabajoPorId(Integer id) {
        return repoTrabajo.findById(id).orElseThrow(() -> new RuntimeException("Trabajo no encontrado"));
    }

    public Orden buscarOrdenesPorClienteId(Integer clienteId){
        return repoOrden.findByClienteId(clienteId).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Orden buscarOrdenPorPatente(String patente){
        return repoOrden.findByPatente(patente).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado"));
    }

    public Trabajo buscarTrabajosPorMecanicoId(Integer mecanicoId){
        return repoTrabajo.findByMecanicoId(mecanicoId).orElseThrow(() -> new RuntimeException("Mecanico no encontrado"));
    }

    public Orden crearOrden(Orden orden) {
        return repoOrden.save(orden);
    }

    public Orden actualizarOrden(Integer id, Orden ordenActualizada) {
        Orden ordenExistente = repoOrden.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        ordenExistente.setObservaciones(ordenActualizada.getObservaciones());
        ordenExistente.setEstado(ordenActualizada.getEstado());
        ordenExistente.setFechaOrden(ordenActualizada.getFechaOrden());

        return repoOrden.save(ordenExistente);
    }

    public void eliminarOrden(Integer id) {
        Orden ordenExistente = repoOrden.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        repoOrden.delete(ordenExistente);
    }


}
