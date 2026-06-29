package com.ty.edbms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.mysql.cj.protocol.Resultset;

public class EmployeeImplementation  implements EmployeeInterface{

	Scanner scanner= new Scanner(System.in);
	public int getLastId() {
		 int id = 1;
		try {
			
		   
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
		    PreparedStatement preparedStatement = connection.prepareStatement(" select max(id) from employee");
		    ResultSet resultSet = preparedStatement.executeQuery();
		    resultSet.next();
		    id = resultSet.getInt(1);
		   
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return id;
	
		
	}
	
	int count = getLastId();
	public void addEmployee() {
// JDBC FIVE STEPS
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
            PreparedStatement preparedStatement = connection.prepareStatement("insert into employee values(?,?,?,?)");
//            System.out.println("Enter id");
//            preparedStatement.setInt(1, scanner.nextInt());
            count++;
            preparedStatement.setInt(1, count);
            System.out.println("Enter name");
            preparedStatement.setString(2, scanner.next());
            System.out.println("Enter age");
            preparedStatement.setInt(3, scanner.nextInt());
            System.out.println("Enter salary");
            preparedStatement.setDouble(4, scanner.nextDouble());
            System.out.println("Data Saved");
            preparedStatement.executeUpdate();
            connection.close();
            
            
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	}

	@Override
	public void removeEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
	        PreparedStatement preparedStatement = connection.prepareStatement("delete from employee where id=?");
	        System.out.println("Enter id to be deleted");	
	        int id = scanner.nextInt();
	        preparedStatement.setInt(1, id);
	        preparedStatement.executeUpdate();
	        connection.close();
	        System.out.println("DATA DELETED");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void displayEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
	        PreparedStatement preparedStatement = connection.prepareStatement("delete from employee ");
	        
	        preparedStatement.executeUpdate();
	        connection.close();
	        System.out.println("ALL DATA DELETED");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}

	@Override
	public void displayAllEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
	        PreparedStatement preparedStatement = connection.prepareStatement("select * from employee");
	        ResultSet resultSet = preparedStatement.executeQuery();
	        while(resultSet.next()) {
	        	System.out.println("Employee: "+resultSet.getInt(1));
	        	System.out.println("Employee: "+resultSet.getString(2));
	        	System.out.println("Employee: "+resultSet.getInt(3));
	        	System.out.println("Employee: "+resultSet.getDouble(4));

	        	System.out.println("====================");

	        }
	        connection.close();
	        System.out.println("DATA DISPLAYED");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}

	@Override
	public void updateEmployee() {
		
	}

	@Override
	public void countEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
	        PreparedStatement preparedStatement = connection.prepareStatement("select count(*) from employee");
	        System.out.println("The total number of employees present in the company are : ");	
	        preparedStatement.execute();
	        ResultSet resultSet= preparedStatement.executeQuery();
	        
	        while(resultSet.next()) {
	        	System.out.println(resultSet.getInt(1));
	        }
	        connection.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void sortEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee-db-management","root","root");
	        System.err.println("select the basis upon which you need to sort");
	        System.out.println("1.Name\n2.Age\n3.Salary\n: ");
	        System.out.println("Enter your choice");
	        int choice = scanner.nextInt();
	        switch(choice) {
	        case 1:{
	        	PreparedStatement preparedStatement = connection.prepareStatement("select * from employee order by name");
	        	ResultSet resultSet = preparedStatement.executeQuery();
	        	while(resultSet.next()) {
	        		System.out.println("Employee: "+resultSet.getInt(1));
		        	System.out.println("Employee: "+resultSet.getString(2));
		        	System.out.println("Employee: "+resultSet.getInt(3));
		        	System.out.println("Employee: "+resultSet.getDouble(4));
	        	}
	        	preparedStatement.close();
	        	 connection.close();
	        }
	        	 
	        case 2:{
	        	PreparedStatement preparedStatement = connection.prepareStatement("select * from employee order by age");
	        	ResultSet resultSet = preparedStatement.executeQuery();
	        	while(resultSet.next()) {
	        		System.out.println("Employee: "+resultSet.getInt(1));
		        	System.out.println("Employee: "+resultSet.getString(2));
		        	System.out.println("Employee: "+resultSet.getInt(3));
		        	System.out.println("Employee: "+resultSet.getDouble(4));
	        	}
	        	preparedStatement.close();
	        	 connection.close();
	        	 
	        }
	        case 3:{
	        	PreparedStatement preparedStatement = connection.prepareStatement("select * from employee order by salary");
	        	ResultSet resultSet = preparedStatement.executeQuery();
	        	while(resultSet.next()) {
	        		System.out.println("Employee: "+resultSet.getInt(1));
		        	System.out.println("Employee: "+resultSet.getString(2));
		        	System.out.println("Employee: "+resultSet.getInt(3));
		        	System.out.println("Employee: "+resultSet.getDouble(4));
	        	}
	        	preparedStatement.close();
	        	 connection.close();
	        }
	        }
	       
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}				
	}

	@Override
	public void findEmployeeWithHighestSalary() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void findEmloyeeWithLowestSalary() {
		// TODO Auto-generated method stub
		
	}

}
