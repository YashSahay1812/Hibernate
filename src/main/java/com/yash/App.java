package com.yash;

import com.yash.entity.Student;
import com.yash.entity.StudentAddress;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;

public class App
{
    public static void main( String[] args ) throws IOException {
        final Configuration cfg = new Configuration();
        cfg.configure("hibernate-config.xml");
        final SessionFactory sessionFactory = cfg.buildSessionFactory();
        System.out.println(sessionFactory);


        // Create an object of Student entity
        final Student student = new Student(101, "Yash", "Hyderabad");


        //Create an object of StudentAddress entity
        final StudentAddress studentAddress = new StudentAddress();
        studentAddress.setCity("Sasaram");
        studentAddress.setStreet("G.T. Road");
        studentAddress.setCurrent(false);
        studentAddress.setAddedAt(LocalDate.now());

        final FileInputStream fis = new FileInputStream("src/main/resources/images/location.jpg");
        byte[] image = new byte[fis.available()];
        fis.read(image);
        fis.close();

        studentAddress.setImage(image);


        // Let's save it in database now
        Session session = sessionFactory.openSession();
        Transaction trx = session.beginTransaction();
        session.persist(student);
        session.persist(studentAddress);
        trx.commit();
        session.close();
    }
}
