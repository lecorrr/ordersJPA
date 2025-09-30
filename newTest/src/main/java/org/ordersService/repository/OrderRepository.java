package org.ordersService.repository;

import jakarta.persistence.EntityManager;
import org.ordersService.entity.OrderEntity;

import java.util.List;

public class OrderRepository {
    public void save(EntityManager em, OrderEntity o) { em.persist(o); }
    public List<OrderEntity> all(EntityManager em) {
        return em.createQuery("select o from OrderEntity o order by o.createdAt desc", OrderEntity.class).getResultList();
    }
    public List<OrderEntity> withMinTotal(EntityManager em, double min) {
        return em.createQuery("select o from OrderEntity o where o.total >= :min order by o.total desc", OrderEntity.class)
                .setParameter("min", min).getResultList();
    }
}