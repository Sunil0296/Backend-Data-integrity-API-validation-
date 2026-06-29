package com.ty.edbms;

import java.util.Scanner;

public class Solution {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		EmployeeInterface employeeInterface= new  EmployeeImplementation();
		System.out.println("1.Insert\n2.Update\n3.Delete\n4.Display\n5.DisplayAll\n6.DeleteAll\n7.Count\n8.Sort\n9.HighestSalary\n10.LowestSalary\n11.Exit");
		System.out.println("Enter Choice");
		int choice = scanner.nextInt();
		
		while(true) {
		switch(choice) {
		case 1: employeeInterface.addEmployee();
			break;
			
		case 2:employeeInterface.updateEmployee();;
			break;
			
		case 3:employeeInterface.removeEmployee();;
			break;
			
		case 4:employeeInterface.displayEmployee();
			break;

		case 5:employeeInterface.displayAllEmployee();
			break;

		case 6:employeeInterface.displayAllEmployee();
			break;
			
		case 7: employeeInterface.countEmployee();
		break;
		
		case 8: employeeInterface.sortEmployee();
		break;
			
		case 11:
			System.out.println("Thank You");
			System.exit(0);
			break;
			
		}
		}
	}
}
