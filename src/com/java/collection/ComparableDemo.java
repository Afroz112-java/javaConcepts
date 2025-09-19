package com.java.collection;
 
import java.util.*;
 
/**
* Main class to demonstrate Comparable and Comparator.
*/
public class ComparableDemo {
    public static void main(String[] args) {
        List<Bikes> bikes = new ArrayList<>();
        bikes.add(new Bikes(3, "Suzuki", 35, 150000));
        bikes.add(new Bikes(1, "Royal Enfield", 30, 300000));
        bikes.add(new Bikes(4, "Honda", 45, 120000));
        bikes.add(new Bikes(2, "Yamaha", 40, 140000));
 
        System.out.println("Original List:");
        for (Bikes l : bikes) {
            System.out.println(l);
        }
 
        // Scenario 1: Default Comparable (price)
        Collections.sort(bikes);
        System.out.println("\nSorted by Price (Comparable):");
        for (Bikes l : bikes) {
            System.out.println(l);
        }
 
        // Scenario 2: Sort by Brand
        Collections.sort(bikes, new BrandComparator());
        System.out.println("\nSorted by Brand (Comparator):");
        for (Bikes l : bikes) {
            System.out.println(l);
        }
 
        // Scenario 3: Sort by Milage
        Collections.sort(bikes, new MilageComparator());
        System.out.println("\nSorted by Milage (Comparator):");
        for (Bikes l : bikes) {
            System.out.println(l);
        }
 
        // Scenario 4: Sort by ID
        Collections.sort(bikes, new IdComparator());
        System.out.println("\nSorted by ID (Comparator):");
        for (Bikes l : bikes) {
            System.out.println(l);
        }
    }
}