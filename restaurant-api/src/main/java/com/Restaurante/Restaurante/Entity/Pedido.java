package com.Restaurante.Restaurante.Entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<PedidoItem> items = new ArrayList<>();

    private Boolean pedidoListo = false;
    private Long fechaHoraCreacion;
    private Long fechaHoraListo;
    private boolean esExtra;

    public Pedido() {}

    public double calcularTotal() {
        return items.stream()
                .mapToDouble(PedidoItem::getTotalItem)
                .sum();
    }

    public Long getId() { return id; }
    public Mesa getMesa() { return mesa; }
    public List<PedidoItem> getItems() { return items; }
    public Boolean getPedidoListo() { return pedidoListo; }
    public Long getFechaHoraCreacion() { return fechaHoraCreacion; }
    public Long getFechaHoraListo() { return fechaHoraListo; }
    public boolean isEsExtra() { return esExtra; }

    public void setId(Long id) { this.id = id; }
    public void setMesa(Mesa mesa) { this.mesa = mesa; }
    public void setItems(List<PedidoItem> items) { this.items = items; }
    public void setPedidoListo(Boolean pedidoListo) { this.pedidoListo = pedidoListo; }
    public void setFechaHoraCreacion(Long fechaHoraCreacion) { this.fechaHoraCreacion = fechaHoraCreacion; }
    public void setFechaHoraListo(Long fechaHoraListo) { this.fechaHoraListo = fechaHoraListo; }
    public void setEsExtra(boolean esExtra) { this.esExtra = esExtra; }
}
