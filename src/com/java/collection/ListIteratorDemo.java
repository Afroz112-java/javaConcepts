package com.java.collection;
/*
* ListIterator in Java
* ---------------------
* - Introduced in JDK 1.2
* - Works ONLY on List classes (ArrayList, LinkedList, Vector).
* - Direction: Both Forward & Backward
* - Methods:
*      1) boolean hasNext() / next()
*      2) boolean hasPrevious() / previous()
*      3) int nextIndex(), int previousIndex()
*      4) void remove() → remove element
*      5) void set(E e) → replace element
*      6) void add(E e) → add element
* - Advantage: Can traverse in both directions + can modify list while iterating
*/
 import java.util.*;
public class ListIteratorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 LinkedList<String> list = new LinkedList<>();
		 list.add("One");
		 list.add("Two");
		 list.add("Three");
		 
		 //Create ListIterator Cursor
		 ListIterator<String> li = list.listIterator();
		 System.out.println("Forward Direction");
		 while(li.hasNext()) {
		 	System.out.println(li.next());
		 }
		 System.out.println("\nBackward Direction");
		 while(li.hasPrevious()) {
			 System.out.println(li.previous());
		 }
		 
		 //modify while iterating
		 li = list.listIterator();
		 while(li.hasNext()) {
			 String val = li.next();
			 if (val.equals("Two")) {
				 li.set("One");			//Replace Element
				 li.remove();			//Removews the Element
				 li.add("Insted");		//Add New Element
			 }
		 }
		 System.out.println("\n After Modification" + list);
  }	 
}
