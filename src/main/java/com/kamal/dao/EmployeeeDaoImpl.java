package com.kamal.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.kamal.entity.Employeee;


public class EmployeeeDaoImpl implements EmployeeeDao {
	
    private static final String INSERT_QUERY = "INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALARY) VALUES(?,?,?,?)";
    private static final String UPDATE_QUERY= "UPDATE EMPLOYEE SET NAME='%s', GENDER='%s', SALARY=%d WHERE ID=%d";
    private static final String DELETE_QUERY="DELETE FROM EMPLOYEE WHERE ID=%d";
    private static final String SELECT_QUERY="SELECT * EMPLOYEE WHERE NAME=?";

	
      static Connection connection=null;
	
	static {
		
		try {
			 connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "Kamal@2603");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

		
	}


	@Override
	public void saveEmpl(Employeee e) {

		try (PreparedStatement ps = connection.prepareStatement("INSERT INTO EMPLOYEE (ID,NAME,GENDER,SALARY) VALUES(?,?,?,?)")) {

			ps.setInt(1, e.getId());
			ps.setString(2, e.getName());
			ps.setString(3, e.getGender());
			ps.setInt(4, e.getSalary());
			
			ps.executeUpdate();
			
			
		} catch (SQLException e1) {
			e1.printStackTrace();
		}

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
	public void printAllEmpls() throws SQLException {
		// TODO Auto-generated method stub
		Statement statement = connection.createStatement();
//		statement.executeQuery(SELECT_QUERY);
		ResultSet resultSet = statement.executeQuery("SELECT * FROM EMPLOYEE");

		while (resultSet.next()) {
			System.out.println("ID = " + resultSet.getInt(1) + "\t NAME = " + resultSet.getString(2) + "\t GENDER = "
					+ resultSet.getString(3) + "\t SALARY = " + resultSet.getInt(4));
		}
		
		
	}

	@Override
	public void getEmplByName(String name) throws SQLException {
		PreparedStatement ps = connection.prepareStatement(" SELECT * FROM EMPLOYEE WHERE NAME=?");
		ps.setString(1, name);
		
		ResultSet rs=ps.executeQuery();
		
		while(rs.next()) {
			System.out.println(rs.getInt("id") +" "+rs.getString("name")+" "+rs.getString("gender")+ " "+rs.getInt("salary"));
		}
		
	}
	

}
