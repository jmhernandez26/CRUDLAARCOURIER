package com.laarcourier;

import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_envio")
public class Envio {
@Column(nullable = false)
private String estado;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "cliente_id")
private Cliente cliente;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_guia", nullable = false)
    private String numeroGuia;

    @Column(nullable = false)
    private String destinatario;

    @Column(nullable = false)
    private String destino;


    protected Envio() {
    }

    public Envio(String numeroGuia, String destinatario, String destino, String estado) {
        this.numeroGuia = numeroGuia;
        this.destinatario = destinatario;
        this.destino = destino;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getDestino() {
        return destino;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
        public Cliente getCliente() {
    return cliente;
}

public void asignarCliente(Cliente cliente) {
    if (cliente == null) {
        throw new IllegalArgumentException("Selecciona un cliente para el envío.");
    }
    this.cliente = cliente;
    }
}