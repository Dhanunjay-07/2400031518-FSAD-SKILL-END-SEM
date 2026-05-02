package com.klef.fsad.exam.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klef.fsad.exam.entity.Booking;

import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();

        Booking book = new Booking("Raj","booked");
        

        s.persist(book);

        tx.commit();
        s.close();

        s = sf.openSession();

        String hql = "from Booking";
        Query<Booking> q1 = s.createQuery(hql, Booking.class);

        List<Booking> l1 = q1.getResultList();

       l1.forEach(st->System.out.println(st));

        s.close();
        sf.close();
    }
}