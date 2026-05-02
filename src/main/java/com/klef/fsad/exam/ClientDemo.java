package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // =========================
        // I. INSERT RECORD
        // =========================
        Delivery d1 = new Delivery("Order1", new Date(), "Delivered", "Food delivery");
        Delivery d2 = new Delivery("Order2", new Date(), "Pending", "Medicine delivery");

        session.save(d1);
        session.save(d2);

        tx.commit();
        session.close();

        System.out.println("Records inserted successfully");

        // =========================
        // II. DELETE USING HQL (POSITIONAL PARAM)
        // =========================
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        int deleteId = 1;

        // HQL with positional parameter (?)
        Query query = session2.createQuery("delete from Delivery where id = ?0");
        query.setParameter(0, deleteId);

        int result = query.executeUpdate();

        tx2.commit();
        session2.close();

        System.out.println("Deleted rows: " + result);
    }
}