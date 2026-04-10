package com.mphasis.firsthibernateapp.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
@NamedQuery(name = "findAll", query = "From User")
@NamedQuery(name = "findByName", query = "From User u Where u.name=:nm")

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class User {
	@Id
	private String id;
	private String name;
	@Embedded
	private Address address;

	public User() {
		// TODO Auto-generated constructor stub
	}

	public User(String id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

}
