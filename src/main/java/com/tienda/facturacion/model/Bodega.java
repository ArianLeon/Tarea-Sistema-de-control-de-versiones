package com.tienda.facturacion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bodega")
public class Bodega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBodega;

    private String nombre;
    private String ubicacion;
    private Boolean estado;

    
    @ManyToOne
    @JoinColumn(name = "id_bodeguero", referencedColumnName = "idBodeguero")
    private Bodeguero bodeguero;

    
    @ManyToOne
    @JoinColumn(name = "id_proveedor", referencedColumnName = "idProveedor")
    private Proveedor proveedor;

   
    public Bodega() {
    }

    public Bodega(Long idBodega, String nombre, String ubicacion, Boolean estado, Bodeguero bodeguero, Proveedor proveedor) {
        this.idBodega = idBodega;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.estado = estado;
        this.bodeguero = bodeguero;
        this.proveedor = proveedor;
    }

    
    public Long getIdBodega() {
        return idBodega;
    }

    public void setIdBodega(Long idBodega) {
        this.idBodega = idBodega;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Bodeguero getBodeguero() {
        return bodeguero;
    }

    public void setBodeguero(Bodeguero bodeguero) {
        this.bodeguero = bodeguero;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
}