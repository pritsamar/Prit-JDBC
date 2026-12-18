package com.learning.main;

import java.sql.SQLException;

import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

/**
 * 
 */
public class Main {

	public static void main(String[] args) throws SQLException {

		Employee e = new Employee(13, "Fatima", "Female", 70000);

		EmployeeDao edao = new EmployeeDaoImpl();
		
//		edao.saveEmployee(e);
//		edao.updateEmployee(e);
//		edao.deleteEmployeeById(13);
//		edao.printAllEmployee();
		
		System.out.println(edao.getAllEmployee());
		
		System.out.println("====================================");
		
//		System.out.println(edao.getEmployeeByName("ankit"));
		
		
		
		
		System.out.println("Congrats............");
		

		
		
	}

}
