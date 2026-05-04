package emo.example;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();
        Scanner t=new Scanner(System.in);
        user user = new user(101,"Srikanth", "srikanth@gmail.com");
      
        session.persist(user);

        tx.commit();

        session.close();

        System.out.println("Record inserted successfully!");
    }
}