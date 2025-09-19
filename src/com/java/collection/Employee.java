package com.java.collection;

public class Employee {
		private int Id;
		private String Name;
		private double Salary;
		
		    @Override
		public String toString() {
		    	System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-");
			return "Employee:   \n Id=" + Id + ",\n Name=" + Name + ", \n Salary=" + Salary + "";
		}

			public int getId() {
		        return Id;
		    }

		    public void setId(int id) {
		        this.Id = id;
		    }

		    public String getName() {
		        return Name;
		    }

		    public void setName(String name) {
		        this.Name = name;
		    }

		    public double getSalary() {
		        return Salary;
		    }

		    public void setSalary(double salary) {
		        this.Salary = salary;
		    }
	  }
			