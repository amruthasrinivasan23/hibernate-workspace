package com.mphasis.firsthibernateapp;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.SelectionQuery;

import com.mphasis.firsthibernateapp.model.BlogPost;
import com.mphasis.firsthibernateapp.model.User;
import com.mphasis.firsthibernateapp.util.HibernateUtil;

public class AppQuery {

	public static void main(String[] args) {
//		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
//		session.beginTransaction();
//		SelectionQuery<User> query = session.createSelectionQuery("FROM User", User.class);
//		List<User> users = query.getResultList();
//		for (User u : users) {
//			System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress());
//		}
//		session.getTransaction().commit();
//		session.close();

		// param();

		// agg_count();

		// lazy();

		namedQuery();
	}

	public static void param() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		SelectionQuery<User> query = session.createSelectionQuery("FROM User u Where u.id=:id", User.class);
		query.setParameter("id", "U2");
		User u = query.getSingleResult();
		System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress());
		session.getTransaction().commit();
		session.close();
	}

	public static void agg_count() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		SelectionQuery<Long> query = session.createSelectionQuery("SELECT count(u.id) from User u", Long.class);
		Long count = query.getSingleResult();
		System.out.println("count= " + count);
		session.getTransaction().commit();
		session.close();
	}

	public static void lazy() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		SelectionQuery<BlogPost> query = session.createSelectionQuery("FROM BlogPost bp Where bp.id=:id",
				BlogPost.class);
		query.setParameter("id", "B1");
		BlogPost b = query.getSingleResult();
		System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
		System.out.println(b.getComments());
		session.getTransaction().commit();
		session.close();
	}

	public static void namedQuery() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		SelectionQuery<User> query = session.createNamedSelectionQuery("findAll", User.class);
		List<User> users = query.getResultList();
		for (User u : users) {
			System.out.println(u.getId() + "," + u.getName() + "," + u.getAddress().getCity());
		}
		session.getTransaction().commit();
		session.close();
	}
}
