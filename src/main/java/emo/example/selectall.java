package emo.example;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class selectall {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(user.class)
                .buildSessionFactory();

        Session session = null;

        try {
            session = factory.openSession();
            session.beginTransaction();

            List<user> users = session
                    .createQuery("from user", user.class)
                    .getResultList();

            for (user u : users) {
                System.out.println(u.getId());
                System.out.println(u.getName());
            }

            session.getTransaction().commit();

        } finally {
            if (session != null) session.close();
            factory.close();
        }
    }
}