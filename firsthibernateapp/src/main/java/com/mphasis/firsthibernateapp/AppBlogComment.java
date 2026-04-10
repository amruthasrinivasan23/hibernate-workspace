package com.mphasis.firsthibernateapp;

import org.hibernate.Session;

import com.mphasis.firsthibernateapp.dao.BlogPostDAO;
import com.mphasis.firsthibernateapp.model.BlogPost;
import com.mphasis.firsthibernateapp.model.Comment;
import com.mphasis.firsthibernateapp.util.HibernateUtil;

public class AppBlogComment {

	public static void main(String[] args) {

		// save();
		testblog();
	}

	private static void save() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		BlogPost blog = new BlogPost("B1", "Spring AI", "its very good", "Mr Long");
		Comment c1 = new Comment("C1", "Nice!", "Tom");
		Comment c2 = new Comment("C2", "WOW!", "Ron");
		c1.setBlogpost(blog);
		c2.setBlogpost(blog);
		blog.getComments().add(c1);
		blog.getComments().add(c2);
		session.persist(blog);
		session.getTransaction().commit();
		session.close();
		System.out.println(" saved...");
	}

	private static void testblog() {
		BlogPostDAO blogpostDAO = new BlogPostDAO();
		BlogPost blog = new BlogPost("B3", "oye", "welder", "kong");
		blogpostDAO.addBlog(blog);

		Comment comment3 = new Comment("C3", "Good", "Ron");
		// blogpostDAO.getComments("B2", comment3);
	}

}
