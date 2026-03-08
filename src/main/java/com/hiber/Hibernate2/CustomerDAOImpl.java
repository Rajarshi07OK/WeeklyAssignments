package com.hiber.Hibernate2;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;

public class CustomerDAOImpl {

    EntityManager em;

    public CustomerDAOImpl(EntityManager em) {
        this.em = em;
    }

    public void insertCustomer(Customer customer) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(customer);
        et.commit();
    }

    public void updateCustomer(Customer customer) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.merge(customer);
        et.commit();
    }

    public void deleteCustomerById(int id) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        Customer c = em.find(Customer.class, id);
        if (c != null) {
            em.remove(c);
        }
        et.commit();
    }

    public Customer fetchCustomerById(int id) {
        return em.find(Customer.class, id);
    }
    public Customer fetchCustomerByEmail(String email) {
        return em.createQuery("SELECT c FROM Customer c WHERE c.email = :email", Customer.class)
                 .setParameter("email", email)
                 .getSingleResult();
    }

    public List<Customer> fetchAllCustomers() {
        Query q = em.createQuery("SELECT c FROM Customer c");
        return q.getResultList();
    }
}