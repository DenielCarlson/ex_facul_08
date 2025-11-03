package com.facul.PedidoService.model;


import java.math.BigDecimal;
import java.time.Instant;


public class Pedido {
    private Long id;
    private BigDecimal valor;
    private String usuario;
    private Instant criadoEm;



    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public BigDecimal getValor() { return valor; }

    public void setValor(BigDecimal valor) { this.valor = valor; }

    public String getUsuario() { return usuario; }

    public void setUsuario(String usuario) { this.usuario = usuario; }

    public Instant getCriadoEm() { return criadoEm; }

    public void setCriadoEm(Instant criadoEm) { this.criadoEm = criadoEm; }
}