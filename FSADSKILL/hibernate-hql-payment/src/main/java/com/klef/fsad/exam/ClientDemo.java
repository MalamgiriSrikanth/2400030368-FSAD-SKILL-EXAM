package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();

  // Insert Record

  Payment p = new Payment(101,"Srikanth","2026-03-10","Completed",5000);
  session.save(p);

  System.out.println("Payment Inserted");

  tx.commit();


  // Delete using HQL named parameter

  session = HibernateUtil.getSessionFactory().openSession();
  tx = session.beginTransaction();

  Query q = session.createQuery("delete from Payment where id=:pid");
  q.setParameter("pid",101);

  int result = q.executeUpdate();

  System.out.println("Deleted Rows : "+result);

  tx.commit();
  session.close();

 }

}