package com.kamal.main;
import com.kamal.entity.Employeee;

import java.sql.SQLException;

import com.kamal.dao.EmployeeeDao;
import com.kamal.dao.EmployeeeDaoImpl;


//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.Statement;



public class EmployeeRunner {

	public static void main(String[] args) throws SQLException  {
		
		
		EmployeeeDao edao= new EmployeeeDaoImpl();

//		Persistent Object
		Employeee person = new Employeee(5, "Shuruti", "female", 44585);
//		edao.saveEmpl(person);
		
//		edao.updateEmpl(person);
		
//		edao.deleteEmplById(5);
		

//		edao.saveEmpl(person);
		
//		edao.printAllEmpls();
		edao.getEmplByName("kamal");
		
		
		
		
		
		
		
		
		
//		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "Kamal@2603");
//
//		Statement statement = connection.createStatement();
//
//		statement.executeUpdate("insert into employee(id,name,gender,salary) values (" + person.getId()+ ",'"+person.getName()+"','"+person.getGender()+"',"+person.getSalary()+")");
//		statement.executeUpdate("insert into employee(id,name,gender,salary) values (8,'Ravi Gupta','male',67000)");
//
//		
		System.out.println("Query executed...............");

	}

}


 