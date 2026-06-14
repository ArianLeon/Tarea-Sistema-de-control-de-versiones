package com.tienda.facturacion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bodeguero") 
public class Bodeguero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long idBodeguero;

    private String nombre;
    private String apellido;
    private Boolean estado;

    
    public Bodeguero() {
    }

    public Bodeguero(Long idBodeguero, String nombre, String apellido, Boolean estado) {
        this.idBodeguero = idBodeguero;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estado = estado;
    }

   
    public Long getIdBodeguero() {
        return idBodeguero;
    }

    public void setIdBodeguero(Long idBodeguero) {
        this.idBodeguero = idBodeguero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}