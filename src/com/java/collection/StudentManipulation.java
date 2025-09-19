package com.java.collection;

import java.util.ArrayList;
import java.util.List;

public class StudentManipulation {
	
	     List<Student> student = new ArrayList<>();

	 
	    public void addStudent(Student s) {
	        student.add(s);

	    }
	    public void removeStudent(String course) {
	        for (int i = 0; i < student.size(); i++) {
	            if (student.get(i).getCourse().equals(course)) {
	                student.remove(i);
	                System.out.println("Removed: " + course);
	                return;
	            }
	        }
	        System.out.println("student not found: " + course);
	    }

	  
	    public void showStudents() {
	        for (Student e : student) {
	            System.out.println(e);
	        }
	    }

	public static void main(String[] args) {
		StudentManipulation H = new StudentManipulation();

	     
        H.addStudent(new Student(1, "Ahamad Bhai", 	"ME"));
        H.addStudent(new Student(2, "Afroz Ahamad", "BE"));
        H.addStudent(new Student(3, "Hafeez Bhai", 	"BTECH"));

        System.out.println("All Students:");
        H.showStudents();

        H.removeStudent("ME");
        System.out.println("\nAfter Deletion:");
        H.showStudents();
    }


		

	}