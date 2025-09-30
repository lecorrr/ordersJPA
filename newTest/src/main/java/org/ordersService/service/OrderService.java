package org.ordersService.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.ordersService.entity.OrderEntity;
import org.ordersService.entity.Product;
import org.ordersService.repository.OrderRepository;
import org.ordersService.repository.ProductRepository;
import org.ordersService.util.JPAUtil;

import java.util.List;

public class OrderService {
    private final ProductRepository products = new ProductRepository();
    private final OrderRepository orders = new OrderRepository();

    public Product createProduct(String n, String d, double p) {
        EntityManager em = JPAUtil.em(); EntityTransaction tx = em.getTransaction();
        try { tx.begin(); Product prod = new Product(n, d, p); products.save(em, prod); tx.commit(); return prod; }
        catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; }
        finally { em.close(); }
    }

    public List<Product> listProducts() {
        EntityManager em = JPAUtil.em();
        try { return products.all(em); } finally { em.close(); }
    }

    public OrderEntity placeOrder(Long pid, int qty) {
        EntityManager em = JPAUtil.em(); EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Product p = products.find(em, pid);
            if (p == null) throw new IllegalArgumentException("Product not found " + pid);
            OrderEntity o = new OrderEntity(p, qty);
            orders.save(em, o);
            tx.commit(); return o;
        } catch (RuntimeException e) { if (tx.isActive()) tx.rollback(); throw e; }
        finally { em.close(); }
    }

    public List<OrderEntity> listOrders() {
        EntityManager em = JPAUtil.em();
        try { return orders.all(em); } finally { em.close(); }
    }

    public List<OrderEntity> listOrdersMin(double min) {
        EntityManager em = JPAUtil.em();
        try { return orders.withMinTotal(em, min); } finally { em.close(); }
    }
}
