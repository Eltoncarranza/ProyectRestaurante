package com.Restaurante.Restaurante.dto;

import com.Restaurante.Restaurante.Enum.MesaEstado;

public class MesaDTO {

    private Long id;
    private Integer numero;
    private MesaEstado estado;
    private String color;
    private Long pedidoActualId;

    public MesaDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public MesaEstado getEstado() { return estado; }
    public void setEstado(MesaEstado estado) { this.estado = estado; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Long getPedidoActualId() { return pedidoActualId; }
    public void setPedidoActualId(Long pedidoActualId) {
        this.pedidoActualId = pedidoActualId;
    }
}
