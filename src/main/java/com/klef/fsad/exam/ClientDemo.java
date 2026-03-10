package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // I. Insert record using persistent object
        Transaction tx1 = session.beginTransaction();
        Restaurant r1 = new Restaurant();
        r1.setName("Spice Garden");
        r1.setDate(new Date());
        r1.setStatus("Open");
        r1.setLocation("Vijayawada");
        r1.setContactNumber("9876543210");

        session.persist(r1);
        tx1.commit();
        System.out.println("Inserted Restaurant: " + r1.getName());

        // II. Update fields using HQL with named parameters
        Transaction tx2 = session.beginTransaction();
        String hqlUpdate = "UPDATE Restaurant SET name = :newName, status = :newStatus WHERE id = :rid";
        Query queryUpdate = session.createQuery(hqlUpdate);
        queryUpdate.setParameter("newName", "Spice Heaven");
        queryUpdate.setParameter("newStatus", "Closed");
        queryUpdate.setParameter("rid", r1.getId());

        int rowsUpdated = queryUpdate.executeUpdate();
        tx2.commit();
        System.out.println("Rows updated: " + rowsUpdated);

        // III. Select records using HQL
        Transaction tx3 = session.beginTransaction();
        String hqlSelect = "FROM Restaurant WHERE status = :status";
        Query<Restaurant> querySelect = session.createQuery(hqlSelect, Restaurant.class);
        querySelect.setParameter("status", "Closed");
        List<Restaurant> closedRestaurants = querySelect.list();

        System.out.println("Closed Restaurants:");
        for (Restaurant r : closedRestaurants) {
            System.out.println("ID: " + r.getId() + ", Name: " + r.getName());
        }
        tx3.commit();

        session.close();
        factory.close();
    }
}
