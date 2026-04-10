package com.mphasis.firsthibernateapp;

import com.mphasis.firsthibernateapp.dao.EmployeeDAO;

public class AppEmployeeDepartment {
	public static void main(String[] args) {

		EmployeeDAO edao = new EmployeeDAO();
		/*
		 * Employee e = new Employee("E1", "Tom", 2000000); edao.addEmployee(e);
		 */
		/*
		 * Department d = new Department("D1", "Sales"); edao.addDepatment(d);
		 */

		edao.assign("E1", "D1");
	}

}
