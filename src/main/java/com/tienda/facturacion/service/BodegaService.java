package com.tienda.facturacion.service;

import com.tienda.facturacion.model.Bodega;
import com.tienda.facturacion.repository.BodegaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BodegaService {

    @Autowired
    private BodegaRepository repository;

  
    public List<Bodega> listarTodas() {
        return repository.findAll();
    }

 
    public Optional<Bodega> buscarPorId(Long id) {
        return repository.findById(id);
    }

 
    public Bodega guardar(Bodega bodega) {
        return repository.save(bodega);
    }


    public Bodega actualizar(Long id, Bodega datosNuevos) {
        return repository.findById(id).map(bodegaExistente -> {
            bodegaExistente.setNombre(datosNuevos.getNombre());
            bodegaExistente.setUbicacion(datosNuevos.getUbicacion());
            bodegaExistente.setEstado(datosNuevos.getEstado());
            bodegaExistente.setBodeguero(datosNuevos.getBodeguero()); 
            bodegaExistente.setProveedor(datosNuevos.getProveedor()); 
            return repository.save(bodegaExistente);
        }).orElseThrow(() -> new RuntimeException("Bodega no encontrada con ID: " + id));
    }

    
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}