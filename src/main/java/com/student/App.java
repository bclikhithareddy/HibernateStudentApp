package com.student;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class App {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // (a) Insert 10 Students
        for(int i=1; i<=10; i++) {
            Student s = new Student(i, "Student"+i, 30 + i);
            session.save(s);
        }

        tx.commit();
        System.out.println("10 Records Inserted");

        // (b) Update Student record (id=5)
        session.beginTransaction();
        Student st = session.get(Student.class, 5);
        st.setMarks(95);
        session.update(st);
        session.getTransaction().commit();
        System.out.println("Student Updated");

        // (c) Delete students with marks < 35
        session.beginTransaction();
        Query deleteQuery = session.createQuery(
                "delete from Student where marks < 35");
        deleteQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println("Low mark students deleted");

        // (d) Display all records
        session.beginTransaction();
        Query query = session.createQuery("from Student");
        List<Student> list = query.list();

        System.out.println("Final Student Records:");
        for(Student s : list) {
            System.out.println(
                    s.getId()+" "+
                    s.getName()+" "+
                    s.getMarks()
            );
        }

        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}
