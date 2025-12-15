package com.HibernateEntityMapping.Hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        // load congiguration and build session factory
      	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	    
      	// open session
      	Session session = factory.openSession();
      	
      	//begin transaction
      	Transaction transaction = session.beginTransaction();
      	
    
      	// select student whose marks is greater that 90
      	String hql = "FROM Student s WHERE s.marks > 90";
      	
        Query<Student> query = session.createQuery(hql, Student.class);
      	List<Student> students = query.getResultList();
      	
      	// displaying students
      	for(Student s : students) {
	  		System.out.println("ID: " + s.getId() + ", Name: " + s.getName() + ", Email: " + s.getEmail() + ", Marks: " + s.getMarks());
	  	}
      	
      	//commit transaction
	  	transaction.commit();
	  	
	  	//close session
	  	session.close();
	  	
	  	//close factory
	  	factory.close();
	  	
 
        
    }
}
