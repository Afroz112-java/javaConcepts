package com.java.collection;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManipulation {

	List<Employee> employees = new ArrayList<>();

	public void addEmployees() {
		Employee emp1 = new Employee();
		emp1.setId(111);
		emp1.setName("Furkhan");
		emp1.setSalary(10000);

		Employee emp2 = new Employee();
		emp2.setId(222);
		emp2.setName("Sonu");
		emp2.setSalary(15000);

		Employee emp3 = new Employee();
		emp3.setId(333);
		emp3.setName("Naseer");
		emp3.setSalary(20000);

		Employee emp4 = new Employee();
		emp4.setId(444);
		emp4.setName("Ishaq");
		emp4.setSalary(25000);

		employees.add(emp1);
		employees.add(emp2);
		employees.add(emp3);
		employees.add(emp4);
	}
	//addSingleemployee
	void addSingleEmployee(Employee e)
	{
		employees.add(e);
		System.out.println(e);
	}
	//addlistEmployee
	void addlistEmployee(Employee emp6)
	{
		employees.add(emp6);
		System.out.println(emp6);
	}
	void displayEmployees() {
		System.out.println("Employee List:");
		for (Employee e : employees) {
			System.out.println("ID: " + e.getId());
			System.out.println("Name: " + e.getName());
			System.out.println("Salary: " + e.getSalary());
			System.out.println("-------------***-------------");
		}
	}

	public static void main(String[] args) {
		EmployeeManipulation employees = new EmployeeManipulation();
		employees.addEmployees();
		employees.displayEmployees();
	
		Employee emp5 = new Employee();
		emp5.setId(555);
		emp5.setName("Sharukh");
		emp5.setSalary(52226);
		employees.addSingleEmployee(emp5);
		
		Employee emp6 = new Employee();
		emp6.setId(666);
		emp6.setName("Imran");
		emp6.setSalary(25489);
        employees.addlistEmployee(emp6);
	}
}
