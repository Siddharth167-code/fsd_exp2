package com.example.hibernatecrud;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {

        // Load configuration
        SessionFactory factory = new Configuration()
                .configure("orders.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            // CREATE
            session.beginTransaction();

            Product p = new Product("Laptop", 50000);
            session.save(p);

            session.getTransaction().commit();

            System.out.println("Product saved!");

        } finally {
            session.close();
            factory.close();
        }
    }
}