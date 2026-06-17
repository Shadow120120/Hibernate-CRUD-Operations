package com.example.hibernate_demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class HibernateDemoApplication {

    public static void main(String[] args) {
        //insert
        Student s = new Student();
        s.setUsn(102);
        s.setName("Girish"); // insert
        s.setDepartment("Computer Science");

//update
//        Student s = new Student();
//        s.setUsn(102);
//        s.setName("Raj"); // insert
//        s.setDepartment("Commerce");




        Configuration config = new Configuration();
        config.addAnnotatedClass(com.example.hibernate_demo.Student.class);
        config.configure();
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(s);//save

        //fetching
//        Student s=session.find(Student.class,101);

        //update
//        session.merge(s);//If the object/primarykey  is there it will update otherwise it will insert

//        Student s=session.find(Student.class,102);
//        session.remove(s);//find it and remove it
        transaction.commit();//used while insert, update
//System.out.println(s);
        session.close();
        factory.close();
    }
}
