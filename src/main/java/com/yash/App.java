package com.yash;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App
{
    public static void main( String[] args ) {
        final Configuration cfg = new Configuration();
        cfg.configure("hibernate-config.xml");
        final SessionFactory sessionFactory = cfg.buildSessionFactory();

        System.out.println(sessionFactory);
    }
}
