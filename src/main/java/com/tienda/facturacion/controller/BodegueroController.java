package com.tienda.facturacion.controller;

import com.tienda.facturacion.model.Bodeguero;
import com.tienda.facturacion.service.BodegueroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bodegueros") 
@CrossOrigin(origins = "*") 
public class BodegueroController {

    @Autowired
    private BodegueroService service;

   
    @GetMapping
    public List<Bodeguero> listar() {
        return service.listarTodos();
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Bodeguero> obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

 
    @PostMapping
    public Bodeguero crear(@RequestBody Bodeguero bodeguero) {
        return service.guardar(bodeguero);
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Bodeguero> actualizar(@PathVariable Long id, @RequestBody Bodeguero bodeguero) {
        try {
            return ResponseEntity.ok(service.actualizar(id, bodeguero));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}