package com.yash;

import com.yash.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App
{
    public static void main( String[] args ) {
        final Configuration cfg = new Configuration();
        cfg.configure("hibernate-config.xml");
        final SessionFactory sessionFactory = cfg.buildSessionFactory();
        System.out.println(sessionFactory);

        // Create an object of Student entity
        final Student student = new Student(101, "Yash", "Hyderabad");

        // Let's save it in database now
        Session session = sessionFactory.openSession();
        Transaction trx = session.beginTransaction();
        session.persist(student);
        trx.commit();
        session.close();
    }
}
