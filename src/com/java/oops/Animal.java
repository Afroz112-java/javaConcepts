package com.java.oops;

import java.io.Serializable;
public class Animal {
		String Color;
 		Serializable age;
		
	public void eat() {
		System.out.println("I am Eating");
	}
	
	public static void main(String[] args) {	
		Animal dog = new Animal();
		dog.eat();
		System.out.println(dog.age ="age = years");
		System.out.println(dog.Color = "Color = White");
	}

}