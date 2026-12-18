package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.learning.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {
	
	
	public static final String INSERT_QUERY = "INSERT INTO EMPLOYEE (ID, NAME, GENDER, SALARY) VALUES (%d,'%s','%s',%d)";
	public static final String UPDATE_QUERY = "UPDATE EMPLOYEE SET NAME = '%s' , SALARY = %d WHERE ID = %d";
	public static final String DELETE_QUERY = "DELETE FROM EMPLOYEE WHERE ID = %d";

	private static Connection connection;

	static {

		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/advjava", "root", "root");
		
		
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void saveEmployee(Employee employee) {

		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate(String.format(INSERT_QUERY, employee.getId(),employee.getName(),employee.getGender(),employee.getSalary()));

			
			System.err.println(String.format(INSERT_QUERY, employee.getId(),employee.getName(),employee.getGender(),employee.getSalary()));

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {
		
		Statement statement = connection.createStatement();
		statement.executeUpdate(String.format(UPDATE_QUERY, employee.getName(),employee.getSalary(),employee.getId()));

		System.out.println(String.format(UPDATE_QUERY, employee.getName(),employee.getSalary(),employee.getId()));
	}

	@Override
	public void deleteEmployeeById(int id) {

		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate(String.format(DELETE_QUERY, id));

			
			System.err.println(String.format(DELETE_QUERY, id));

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printAllEmployee() {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}

}
