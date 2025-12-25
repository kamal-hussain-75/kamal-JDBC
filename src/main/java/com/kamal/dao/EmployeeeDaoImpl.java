package com.kamal.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.kamal.entity.Employeee;

public class EmployeeeDaoImpl implements EmployeeeDao {
	
	private static final String INSERT_QUERY= "INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALARY) VALUES(%d,'%s','%s',%d)";
	private static final String UPDATE_QUERY= "UPDATE EMPLOYEE SET NAME='%s', GENDER='%s', SALARY=%d WHERE ID=%d";
   private static final String DELETE_QUERY="DELETE FROM EMPLOYEE WHERE ID=%d";

	
      static Connection connection=null;
	
	static {
		
		try {
			 connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "Kamal@2603");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

		
	}

	@Override
	public void saveEmpl(Employeee e) throws SQLException  {
		
		 Statement statement = connection.createStatement();
			statement.executeUpdate(String.format(INSERT_QUERY, e.getId(),e.getName(),e.getGender(),e.getSalary()));
            System.out.println("insert into employee(id,name,gender,salary) values (" + e.getId()+ ",'"+e.getName()+"','"+e.getGender()+"',"+e.getSalary()+")");
            
	}

	@Override
	public void updateEmpl(Employeee e) {
		// TODO Auto-generated method stub
		try (Statement statement = connection.createStatement()){
			statement.executeUpdate(String.format(UPDATE_QUERY , e.getName(),e.getGender(),e.getSalary(),e.getId()));
		} catch (SQLException e1) {
		
			e1.printStackTrace();
		}

		
	}

	@Override
	public Employeee getEmplById(int e) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteEmplById(int e) throws SQLException {
		// TODO Auto-generated method stub
		Statement statement = connection.createStatement();
		statement.executeUpdate(String.format(DELETE_QUERY, e));
        
	}

	@Override
	public Employeee deleteEmplByName(String e) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employeee> getAllEmpls() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printAllEmpls() {
		// TODO Auto-generated method stub
		
	}
	

}
