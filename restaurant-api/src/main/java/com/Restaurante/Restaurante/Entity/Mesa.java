package com.Restaurante.Restaurante.Entity;

import java.util.ArrayList;
import java.util.List;

import com.Restaurante.Restaurante.Enum.MesaEstado;
import jakarta.persistence.*;

@Entity
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer numero;

    @Enumerated(EnumType.STRING)
    private MesaEstado estado;

    private Long tiempoInicioEstado;

    @OneToMany(mappedBy = "mesa", cascade = CascadeType.ALL)
    private List<Pedido> pedidos = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "pedido_actual_id")
    private Pedido pedidoActual;

    private String color;

    public Mesa() {}

    public Long getId() { return id; }
    public Integer getNumero() { return numero; }
    public MesaEstado getEstado() { return estado; }
    public Long getTiempoInicioEstado() { return tiempoInicioEstado; }
    public List<Pedido> getPedidos() { return pedidos; }
    public Pedido getPedidoActual() { return pedidoActual; }
    public String getColor() { return color; }

    public void setId(Long id) { this.id = id; }
    public void setNumero(Integer numero) { this.numero = numero; }
    public void setEstado(MesaEstado estado) { this.estado = estado; }
    public void setTiempoInicioEstado(Long tiempoInicioEstado) { this.tiempoInicioEstado = tiempoInicioEstado; }
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }
    public void setPedidoActual(Pedido pedidoActual) { this.pedidoActual = pedidoActual; }
    public void setColor(String color) { this.color = color; }
    
    
}
