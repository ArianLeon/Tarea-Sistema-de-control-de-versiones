package com.tienda.facturacion.service;

import com.tienda.facturacion.model.Bodeguero;
import com.tienda.facturacion.repository.BodegueroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BodegueroService {

    @Autowired
    private BodegueroRepository repository;

    
    public List<Bodeguero> listarTodos() {
        return repository.findAll();
    }

    
    public Optional<Bodeguero> buscarPorId(Long id) {
        return repository.findById(id);
    }

   
    public Bodeguero guardar(Bodeguero bodeguero) {
        return repository.save(bodeguero);
    }

   
    public Bodeguero actualizar(Long id, Bodeguero datosNuevos) {
        return repository.findById(id).map(bodegueroExistente -> {
            bodegueroExistente.setNombre(datosNuevos.getNombre());
            bodegueroExistente.setApellido(datosNuevos.getApellido());
            bodegueroExistente.setEstado(datosNuevos.getEstado());
            return repository.save(bodegueroExistente);
        }).orElseThrow(() -> new RuntimeException("Bodeguero no encontrado con ID: " + id));
    }

    
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}