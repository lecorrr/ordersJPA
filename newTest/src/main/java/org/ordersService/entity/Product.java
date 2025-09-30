package org.ordersService.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String description;
    private double price;

    protected Product() {}
    public Product(String name, String description, double price) {
        this.name = name; this.description = description; this.price = price;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(double price) { this.price = price; }
    @Override public boolean equals(Object o) { return o instanceof Product p && Objects.equals(id, p.id); }
    @Override public int hashCode() { return Objects.hashCode(id); }
    @Override public String toString() { return "Product[" + id + ", " + name + ", " + price + "]"; }
}