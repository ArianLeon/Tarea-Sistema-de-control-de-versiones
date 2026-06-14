package com.tienda.facturacion.service;

import com.tienda.facturacion.model.Proveedor;
import com.tienda.facturacion.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProveedorService {

    @Autowired
    private ProveedorRepository repository;

   
    public List<Proveedor> listarTodos() {
        return repository.findAll();
    }

 
    public Optional<Proveedor> buscarPorId(Long id) {
        return repository.findById(id);
    }

 
    public Proveedor guardar(Proveedor proveedor) {
        return repository.save(proveedor);
    }


    public Proveedor actualizar(Long id, Proveedor datosNuevos) {
        return repository.findById(id).map(proveedorExistente -> {
            proveedorExistente.setRuc(datosNuevos.getRuc());
            proveedorExistente.setNombreComercial(datosNuevos.getNombreComercial());
            proveedorExistente.setRepresentanteLegal(datosNuevos.getRepresentanteLegal());
            proveedorExistente.setCredito(datosNuevos.getCredito());
            proveedorExistente.setDireccion(datosNuevos.getDireccion());
            proveedorExistente.setTelefono(datosNuevos.getTelefono());
            proveedorExistente.setEstado(datosNuevos.getEstado());
            return repository.save(proveedorExistente);
        }).orElseThrow(() -> new RuntimeException("Proveedor no encontrado con ID: " + id));
    }

  
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}