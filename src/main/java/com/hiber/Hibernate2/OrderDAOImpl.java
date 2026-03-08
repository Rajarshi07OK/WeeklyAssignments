package com.hiber.Hibernate2;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class OrderDAOImpl {

    EntityManager em;

    public OrderDAOImpl(EntityManager em) {
        this.em = em;
    }

    public void updateOrder(Orders order) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.merge(order);
        et.commit();
    }

    public Orders fetchOrderById(int id) {
        return em.find(Orders.class, id);
    }
}