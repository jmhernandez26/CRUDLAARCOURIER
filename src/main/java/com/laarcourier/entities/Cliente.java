
package com.laarcourier.entities;

import jakarta.persistence.*;
import java.util.List;

// Entidad Cliente de LAARCOURIER
@Entity
@Table(name = "tb_cliente")
public class Cliente {

    // Clave primaria del cliente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cli_id")
    private Long idCliente;

    // Nombre del cliente
    @Column(name = "nombre", nullable = false)
    private String nombre;

    // Cedula del cliente
    @Column(name = "cedula")
    private String cedula;

    // Telefono del cliente
    @Column(name = "telefono")
    private String telefono;

    // Relacion de un cliente con varios paquetes
    @OneToMany(mappedBy = "cliente")
    private List<Paquete> paquetes;

    // Constructor vacio
    public Cliente() {
    }

    // Metodos Getters y Setters
    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Paquete> getPaquetes() {
        return paquetes;
    }

    public void setPaquetes(List<Paquete> paquetes) {
        this.paquetes = paquetes;
    }
}
