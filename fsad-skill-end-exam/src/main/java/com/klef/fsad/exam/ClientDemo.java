package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Transport t1 = new Transport("Bus", "Active", new Date());
        Transport t2 = new Transport("Truck", "Inactive", new Date());

        session.save(t1);
        session.save(t2);

        tx.commit();

        session.beginTransaction();

        Query<Transport> q = session.createQuery("from Transport", Transport.class);
        List<Transport> list = q.list();

        for(Transport t : list) {
            System.out.println(t.getId()+" "+t.getName()+" "+t.getStatus()+" "+t.getDate());
        }

        session.getTransaction().commit();
        session.close();
        sf.close();
    }
}