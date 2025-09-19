package com.java.collection;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDetails {

    public Employee1 addEmployee() {
        Employee1 emp = new Employee1();
        emp.setName("Virat");
        emp.setId(18);
        emp.setCity("Bangalore");
        System.out.println(emp);
        return emp;
    }

    public List<Employee1> addListEmployee() {
        List<Employee1> list = new ArrayList<>();
        
        Employee1 e = new Employee1();
        e.setName("Rohit");
        e.setId(45);
        e.setCity("Mumbai");
        list.add(e);

        Employee1 e1 = new Employee1();
        e1.setName("Pant");
        e1.setId(17);
        e1.setCity("Lucknow");
        list.add(e1);

        for (Employee1 h : list) {
            System.out.println(h);
        }
        return list;
    }

    public Employee1 addEmployee(String name, int id, String city) {
        Employee1 e = new Employee1();
        e.setName(name);
        e.setId(id);
        e.setCity(city);
        System.out.println(e);
        return e;
    }

    public static void main(String[] args) {
        EmployeeDetails emp = new EmployeeDetails();
           emp.addEmployee();
           emp.addEmployee("Bumrah", 11, "Mumbai");
           emp.addListEmployee();
    }
}
