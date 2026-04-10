package com.mphasis.firsthibernateapp;

import java.math.BigDecimal;

import org.hibernate.Session;

import com.mphasis.firsthibernateapp.model.BankAccount;
import com.mphasis.firsthibernateapp.model.Currency;
import com.mphasis.firsthibernateapp.util.HibernateUtil;

public class AppBanking {

	public static void main(String[] args) {

		// save();
		retrieve();

	}

	public static void save() {
		// Create and persist two accounts
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		BankAccount account1 = new BankAccount();
		account1.setAccountNumber("ACC001");
		account1.setAccountHolderName("Alice Smith");
		account1.setBalance(new BigDecimal("1500.00"));
		account1.setCurrency(new Currency("USD", "$", "en-US"));
		BankAccount account2 = new BankAccount();
		account2.setAccountNumber("ACC002");
		account2.setAccountHolderName("Bob Johnson");
		account2.setBalance(new BigDecimal("2500.50"));
		account2.setCurrency(new Currency("EUR", "€", "de-DE"));
		session.persist(account1);
		session.persist(account2);
		session.getTransaction().commit();
		session.close();
		System.out.println("saved..");
	}

	public static void retrieve() {
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		session.beginTransaction();
		// Retrieve accounts using session.get()
		BankAccount retrievedAcc1 = session.find(BankAccount.class, "ACC001");
		BankAccount retrievedAcc2 = session.find(BankAccount.class, "ACC002");
		// Display account details with currency symbols
		System.out.println(retrievedAcc1.getAccountHolderName() + ": " + retrievedAcc1.getCurrency().getCurrencySymbol()
				+ retrievedAcc1.getBalance());
		// Transfer 500 from account2 to account1
		retrievedAcc1.setBalance(retrievedAcc1.getBalance().add(new BigDecimal("500")));
		retrievedAcc2.setBalance(retrievedAcc2.getBalance().subtract(new BigDecimal("500")));
		// Update the accounts (Hibernate will automatically update due to transaction)
		session.persist(retrievedAcc1);
		session.persist(retrievedAcc2);
		session.getTransaction().commit();
		session.close();
	}

}
