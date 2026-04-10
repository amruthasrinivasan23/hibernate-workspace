package com.mphasis.firsthibernateapp;

import org.hibernate.Session;

import com.mphasis.firsthibernateapp.model.User;
import com.mphasis.firsthibernateapp.util.HibernateUtil;

public class L1CaheDemo {
	public static void main(String[] args) {
		// SingleSession();
		MultiSession();
	}

	private static void SingleSession() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();

		User u = session.find(User.class, "U1");
		System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress().getCity());
		System.out.println("==============================================================");
		u = session.find(User.class, "U1");
		System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress().getCity());
		session.getTransaction().commit();
		session.close();
	}

	// L2 Cache enabled m 0

	private static void MultiSession() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();

		User u = session.find(User.class, "U1");
		System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress().getCity());
		session.getTransaction().commit();
		session.close();
		System.out.println("==============================================================");
		Session session1 = HibernateUtil.getSessionFactory().getCurrentSession();
		session1.beginTransaction();
		u = session1.find(User.class, "U1");
		System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress().getCity());
		session1.getTransaction().commit();
		session1.close();
	}
}
