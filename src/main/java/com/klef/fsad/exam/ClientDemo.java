package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount acc = new CustomerAccount(
                "Karthik",
                "Premium Customer",
                new Date(),
                "ACTIVE"
        );

        session.save(acc);
        System.out.println("Record Inserted Successfully");

        tx.commit();
        session.close();

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount updateAcc = session2.get(CustomerAccount.class, 1);

        if(updateAcc != null)
        {
            updateAcc.setName("Updated Karthik");
            updateAcc.setStatus("INACTIVE");

            session2.update(updateAcc);
            System.out.println("Record Updated Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();
        session2.close();
    }
}
