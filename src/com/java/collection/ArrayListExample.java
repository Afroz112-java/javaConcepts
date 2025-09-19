package com.java.collection;

import java.util.*;

public class ArrayListExample {

	public List<Object> addNames() {
		ArrayList<Object> nameList = new ArrayList<>();
		nameList.add(55.65);
		nameList.add("Haneef");
		nameList.add("Arshad");
		nameList.add("Irshad");
		System.out.println(nameList);
		return nameList;
		
//		for (Object f : nameList) {
//			System.out.println(f);
//		}
//		return nameList;
		//nameList.stream().filter(b->b).collect(Collectors.toList());
	} 
	
	public static void main(String[] args) {
		ArrayListExample example = new ArrayListExample();
		example.addNames();
}
}