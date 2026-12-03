package com.learning.dao;

import java.sql.SQLException;
import java.util.List;

import com.learning.entity.Employee;

public interface EmployeeDao {

	void saveEmployee(Employee employee);

	public void updateEmployee(Employee employee)throws SQLException;

	public void deleteEmployeeById(int id);

	public Employee getEmployeeById(int id)throws SQLException ;
	
	public Employee getEmployeeByName(String name)throws SQLException ;

	public void printAllEmployee() throws SQLException ;

	public List<Employee> getAllEmployee()throws SQLException ;

}
