package com.hiber.Hibernate2;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("AssignUnit");
        EntityManager em = emf.createEntityManager();

        CustomerDAOImpl customerDAO = new CustomerDAOImpl(em);
        OrderDAOImpl orderDAO = new OrderDAOImpl(em);

        Customer c = new Customer();
        c.setId(2);
        c.setCustomerName("Rajarshi");
        c.setEmail("rajarshi@gmail.com");
        c.setGender("Male");
        c.setPhone(9876543210L);
        c.setRegistrationDate(LocalDate.now());

        Orders o = new Orders();
        o.setId(102);
        o.setOrderNumber("ORD102");
        o.setProductName("Laptop");
        o.setQuantity(1);
        o.setPrice(75000);
        o.setOrderDate(LocalDate.now());

        c.setOrder(o);
        o.setCustomer(c);

        customerDAO.insertCustomer(c);

        Customer fetched = customerDAO.fetchCustomerById(2);
        System.out.println(fetched.getCustomerName());

        List<Customer> all = customerDAO.fetchAllCustomers();
        all.forEach(x -> System.out.println(x.getCustomerName()));

        o.setPrice(80000);
        orderDAO.updateOrder(o);

        Orders orderFetched = orderDAO.fetchOrderById(102);
        System.out.println(orderFetched.getProductName());

        customerDAO.deleteCustomerById(2);
        customerDAO.fetchCustomerByEmail("rajarshi@gmail.com");
        System.out.println(c.getCustomerName());

        em.close();
        emf.close();
    }
}