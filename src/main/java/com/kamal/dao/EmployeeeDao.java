package com.kamal.dao;

import java.sql.SQLException;
import java.util.List;

import com.kamal.entity.Employeee;


public interface EmployeeeDao {
	
	public void saveEmpl  (Employeee e) throws SQLException;
	
	public void updateEmpl(Employeee e);
	
	public Employeee getEmplById(int  e);
	
	public void deleteEmplById(int e) throws SQLException;
	
	public Employeee deleteEmplByName(String e);
	
	public List<Employeee> getAllEmpls();
	public void printAllEmpls() throws SQLException;
	public void getEmplByName(String name) throws SQLException;

}
