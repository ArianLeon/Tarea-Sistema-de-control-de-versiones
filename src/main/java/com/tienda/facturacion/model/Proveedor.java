package com.tienda.facturacion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "proveedor") 
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long idProveedor;

    private String ruc;
    private String nombreComercial;
    private String representanteLegal;
    private Integer credito;
    private String direccion;
    private Integer telefono;
    private Boolean estado;

  
    public Proveedor() {
    }

    public Proveedor(Long idProveedor, String ruc, String nombreComercial, String representanteLegal, 
                     Integer credito, String direccion, Integer telefono, Boolean estado) {
        this.idProveedor = idProveedor;
        this.ruc = ruc;
        this.nombreComercial = nombreComercial;
        this.representanteLegal = representanteLegal;
        this.credito = credito;
        this.direccion = direccion;
        this.telefono = telefono;
        this.estado = estado;
    }

   
    public Long getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Long idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public Integer getCredito() {
        return credito;
    }

    public void setCredito(Integer credito) {
        this.credito = credito;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}