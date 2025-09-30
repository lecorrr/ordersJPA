package org.ordersService.repository;

import jakarta.persistence.EntityManager;
import org.ordersService.entity.Product;

import java.util.List;

public class ProductRepository {
    public Product find(EntityManager em, Long id) { return em.find(Product.class, id); }
    public void save(EntityManager em, Product p) { em.persist(p); }
    public List<Product> all(EntityManager em) { return em.createQuery("select p from Product p", Product.class).getResultList(); }
}
