package com.tienda.facturacion.repository;

import com.tienda.facturacion.model.Bodeguero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BodegueroRepository extends JpaRepository<Bodeguero, Long> {
    
}