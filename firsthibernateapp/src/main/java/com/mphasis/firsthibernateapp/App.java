package com.mphasis.firsthibernateapp;

import com.mphasis.firsthibernateapp.dao.ContactDAO;
import com.mphasis.firsthibernateapp.model.Contact;

public class App {
	public static void main(String[] args) {

		ContactDAO contactDAO = new ContactDAO();
		Contact c = new Contact("c1", "Jai", "jai@gmail.com");
		if (contactDAO.save(c)) {
			System.out.println(c.getId() + " Saved...");
		}

	}

	// Now this whole code is been shifted to DAO like ContactDAO

//    	//save();  // create like add using create
//    	//findById("c1");  // to display using update
//    	//del("c1");  //to delete using update
//    	//updateEmail("c2","v@gmail.com");
//    	BookService bs = new BookService();
//    	bs.addBook();
//    }
//    public static void save() {
//    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
//    	session.beginTransaction();
//    	Contact contact = new Contact("c2","veeru","veeru@gmail.com");
//    	session.persist(contact);
//    	session.getTransaction().commit();
//    	session.close();
//    	System.out.println("saved...");
//    }
//    private static void findById(String id) {
//		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
//		session.beginTransaction();
//		Contact c = session.find(Contact.class,id);
//    	System.out.println(c.getId()+","+c.getName()+","+c.getEmail());
//    	session.getTransaction().commit();
//    	session.close();
//	}
//    private static void del(String id) {
//		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
//		session.beginTransaction();
//		Contact c = session.find(Contact.class,id);
//		session.remove(c);
//    	session.getTransaction().commit();
//    	session.close();
//    	System.out.println(id+" deleted...");
//	}
//    private static void updateEmail(String id,String newemail) {
//		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
//		session.beginTransaction();
//		Contact c = session.find(Contact.class,id);
//		c.setEmail(newemail);
//		session.persist(c);
//    	session.getTransaction().commit();
//    	session.close();
//    	System.out.println(id+" updated...");
//	}
}
