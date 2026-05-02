package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Service.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Service s = new Service();

        s.setId(101);
        s.setName("Cleaning");
        s.setDate("02-05-2026");
        s.setStatus("Pending");

        session.persist(s);

        // HQL Update using Named Parameters
        String hql = "update Service set name=:n, status=:st where id=:i";

        Query q = session.createQuery(hql);

        q.setParameter("n", "Repair");
        q.setParameter("st", "Completed");
        q.setParameter("i", 101);

        q.executeUpdate();

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Record Inserted and Updated Successfully");
    }
}