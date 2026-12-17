package com.nizsz.entregas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Entrega {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;
    private String bairro;
    
    @Enumerated(EnumType.STRING)
    private StatusEntrega status;
    private BigDecimal valor; 
    private LocalDate data;
    
    public Entrega() {
    }
    public Entrega(String bairro, StatusEntrega status, BigDecimal valor, LocalDate data) {
        this.bairro = bairro;
        this.status = status;
        this.valor = valor;
        this.data = data;
    
    }

    public Long getId() {
        return id;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public StatusEntrega getStatus() {
        return status;
    }

    public void setStatus(StatusEntrega status) {
        this.status = status;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}