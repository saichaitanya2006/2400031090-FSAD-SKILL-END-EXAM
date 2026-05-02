package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = factory.openSession();

        // INSERT
        session.beginTransaction();

        Department dept = new Department(
                "ECE",
                "Electronics Department",
                new Date(),
                "ACTIVE"
        );

        session.save(dept);
        session.getTransaction().commit();

        System.out.println("Inserted ID: " + dept.getId());

        // DELETE
        session.beginTransaction();

        Department d = session.get(Department.class, dept.getId());
        if (d != null) {
            session.delete(d);
            System.out.println("Deleted ID: " + dept.getId());
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}