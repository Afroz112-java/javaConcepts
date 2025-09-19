package com.java.collection;
import java.util.*;
import java.util.TreeMap;

public class Emp {
    public int display() {
        Map<Integer, Employee0> map = new TreeMap<>();

        Employee0 emp = new Employee0(111, "Ads", "Wipro");
        Employee0 emp1 = new Employee0(222, "Bds", "HCL");
        Employee0 emp2 = new Employee0(333, "Cds", "Tech");
        Employee0 emp3 = new Employee0(444, "Dds", "Cogni");
        Employee0 emp4 = new Employee0(555, "Eds", "Amazon");
        Employee0 emp5 = new Employee0(666, "Fds", "L&T");

        map.put(1, emp5);
        map.put(2, emp);
        map.put(3, emp2);
        map.put(4, emp3);
        map.put(5, emp4);
        map.put(6, emp1);
        
        System.out.println("Employee Details => " + map);
        return 0;
        
          }
    public static void main(String[] args) {
    	Emp e = new Emp();
    	e.display();
    }
    {
    Map<String, Student> map = new TreeMap<>();

    Student s = new Student(101, "Afroz", "CSE");
    Student s1 = new Student(102, "Shaik", "ASE");
    Student s2 = new Student(103, "Ahmed", "BSE");
    Student s3 = new Student(104, "Shaik", "DSE");
    Student s4 = new Student(105, "Rasool", "ESE");
    Student s5 = new Student(101, "Mohammad", "FSE");
    
     map.put("A", s5);
     map.put("B", s2);
     map.put("C", s4);
     map.put("D", s);
     map.put("E", s3);
     map.put("F", s1);
     System.out.println("Student Details:" + map);
}
    public static void main1(String[] args) {
    
   
}