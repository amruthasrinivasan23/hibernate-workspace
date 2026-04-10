package com.mphasis.firsthibernateapp.model;

import org.hibernate.Session;

import com.mphasis.firsthibernateapp.util.HibernateUtil;

public class BookService {

	
	public void addBook() {
		Book b = new Book(6321,"Jivan","kiran","123",2004);
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
    	session.beginTransaction();
    	session.persist(b);
    	session.getTransaction().commit();
    	session.close();
    	System.out.println("saved...");
	}
}
