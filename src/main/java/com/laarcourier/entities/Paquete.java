package com.laarcourier.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_paquete")

public class Paquete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "paq_id")
    private Long id;

    @Column(name = "numero_guia", nullable = false, unique = true)
    private String numeroGuia;

    @Column(name = "remitente", nullable = false)
    private String remitente;

    @Column(name = "destinatario", nullable = false)
    private String destinatario;

    @Column(name = "direccion", nullable = false)
    private String direccion;

    @Column(name = "estado", nullable = false)
    private String estado;
    
    
    // Relacion de muchos paquetes con un cliente
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public Paquete() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNumeroGuia() {
    return numeroGuia;
}

public void setNumeroGuia(String numeroGuia) {
    this.numeroGuia = numeroGuia;
}

public String getRemitente() {
    return remitente;
}

public void setRemitente(String remitente) {
    this.remitente = remitente;
}

public String getDestinatario() {
    return destinatario;
}

public void setDestinatario(String destinatario) {
    this.destinatario = destinatario;
}

public String getDireccion() {
    return direccion;
}

public void setDireccion(String direccion) {
    this.direccion = direccion;
}

public String getEstado() {
    return estado;
}

public void setEstado(String estado) {
    this.estado = estado;
}


    // Obtener el cliente del paquete
    public Cliente getCliente() {
        return cliente;
    }

    // Asignar el cliente al paquete
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

}