package org.ordersService.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Product product;
    private int quantity;
    private double total;
    private LocalDateTime createdAt;

    protected OrderEntity() {}
    public OrderEntity(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.total = product.getPrice() * quantity;
        this.createdAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setQuantity(int quantity) { this.quantity = quantity; this.total = product.getPrice() * quantity; }
    @Override public boolean equals(Object o) { return o instanceof OrderEntity e && Objects.equals(id, e.id); }
    @Override public int hashCode() { return Objects.hashCode(id); }
    @Override public String toString() { return "Order[" + id + ", " + product.getName() + ", qty=" + quantity + ", total=" + total + "]"; }
}
