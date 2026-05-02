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

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx1 = null;
        Transaction tx2 = null;

        try
        {
            // ================= INSERT OPERATION =================
            tx1 = session.beginTransaction();

            Library lib = new Library(
                    "Central Library",
                    "Main Campus Library",
                    new Date(),
                    "Active"
            );

            session.persist(lib);

            tx1.commit();

            System.out.println("Record Inserted Successfully");
            System.out.println("Generated ID: " + lib.getId());

            // ================= DELETE OPERATION =================
            tx2 = session.beginTransaction();

            int deleteId = lib.getId();

            Library l = session.get(Library.class, deleteId);

            if (l != null)
            {
                session.remove(l);   // modern alternative to delete()
                System.out.println("Record Deleted Successfully (ID: " + deleteId + ")");
            } 
            else 
            {
                System.out.println("Record Not Found");
            }

            tx2.commit();
        } 
        catch (Exception e)
        {
            e.printStackTrace();

            if (tx1 != null && tx1.isActive())
                tx1.rollback();

            if (tx2 != null && tx2.isActive())
                tx2.rollback();
        } 
        finally
        {
            session.close();
            factory.close();
        }
    }
}