package com.mphasis.firsthibernateapp;

import org.hibernate.Session;

import com.mphasis.firsthibernateapp.model.Customer;
import com.mphasis.firsthibernateapp.model.Locker;
import com.mphasis.firsthibernateapp.util.HibernateUtil;

public class AppCustomerLocker {
	public static void main(String[] args) {

		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();

		Locker locker = new Locker("L1", "Rack_A", "Big");
		// session.persist(locker);
		Customer customer = new Customer("c1", "Shrek");
		customer.setLoacker(locker);
		session.persist(customer);

		session.getTransaction().commit();
		session.close();
		System.out.println(" saved...");
	}

}
