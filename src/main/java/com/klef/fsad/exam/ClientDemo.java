package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Electric Vehicle");
        v.setDate(new Date());
        v.setStatus("Available");

        session.save(v);

        System.out.println("Vehicle Inserted");

        // UPDATE
        int id = v.getId();

        Vehicle v1 = session.get(Vehicle.class, id);
        v1.setName("Updated Car");
        v1.setStatus("Sold");

        session.update(v1);

        System.out.println("Vehicle Updated");

        tx.commit();

        session.close();
        sf.close();
    }
}