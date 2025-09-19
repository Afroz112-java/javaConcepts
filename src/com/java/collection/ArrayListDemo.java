package com.java.collection;

import java.util.*;

import java.io.*;
 
public class ArrayListDemo {

    public static void main(String[] args) throws Exception {
 
        // ----------------------------

        // 1. Difference between Collection & Collections

        // ----------------------------

        // Collection (interface) → Root interface for List, Set, Queue etc.

        // Collections (class) → Utility class with static methods (like sort, reverse, etc.)

        ArrayList<Integer> list1 = new ArrayList<>();

        Collections.addAll(list1, 5, 2, 8, 1);

        System.out.println("Before sort: " + list1);

        Collections.sort(list1); // Using Collections class utility

        System.out.println("After sort: " + list1);
 
        // ----------------------------

        // 2. ArrayList capacity & constructors

        // ----------------------------

        LinkedList<Integer> defaultList = new LinkedList<>(); // default capacity = 10

        System.out.println("\nDefault capacity ArrayList created.");
 
        new ArrayList<>(20);

        System.out.println("ArrayList with capacity 20 created.");
 
        ArrayList<Integer> copyList = new ArrayList<>(list1); // copy constructor

        System.out.println("Copy constructor: " + copyList);
 
        // ----------------------------

        // 3. Serializable & Cloneable

        // ----------------------------

        // ArrayList implements both Serializable and Cloneable

        System.out.println("\nIs ArrayList Serializable? " + (defaultList instanceof Serializable));

        System.out.println("Is ArrayList Cloneable? " + (defaultList instanceof Cloneable));
 
        // Cloning

        @SuppressWarnings("unchecked")
		ArrayList<Integer> cloned = (ArrayList<Integer>) list1.clone();

        System.out.println("Original list: " + list1);

        System.out.println("Cloned list: " + cloned);
 
        // ----------------------------

        // 4. RandomAccess

        // ----------------------------

        // ArrayList implements RandomAccess → Direct index access O(1)

        if (list1 instanceof RandomAccess) {

            System.out.println("\nArrayList supports RandomAccess");

        }

        System.out.println("Element at index 2 = " + list1.get(2)); // direct access
 
        // ----------------------------

        // 5. Internal shifting on insert/remove

        // ----------------------------

        ArrayList<Integer> shiftList = new ArrayList<>();

        Collections.addAll(shiftList, 1, 2, 3, 4, 5);

        System.out.println("\nOriginal shiftList: " + shiftList);
 
        // Insert at middle (index 2)

        shiftList.add(2, 99); 

        System.out.println("After inserting 99 at index 2: " + shiftList);

        // internally elements 3,4,5 shifted right
 
        // Remove at middle (index 3)

        shiftList.remove(3);

        System.out.println("After removing element at index 3: " + shiftList);

        // internally elements shifted left
 
        // ----------------------------

        // 6. Retrieval vs Add/Remove Performance

        // ----------------------------

        long start, end;

        ArrayList<Integer> perfList = new ArrayList<>();

        for (int i = 0; i < 1_000_00; i++) perfList.add(i);
 
        // Retrieval - O(1)

        start = System.nanoTime();

        perfList.get(50_000);

        end = System.nanoTime();

        System.out.println("\nRetrieval at index 50000 took " + (end - start) + " ns");
 
        // Insert at middle - O(n)

        start = System.nanoTime();

        perfList.add(50_000, -1);

        end = System.nanoTime();

        System.out.println("Insertion at middle took " + (end - start) + " ns");
 
        // Remove at middle - O(n)

        start = System.nanoTime();

        perfList.remove(50_000);

        end = System.nanoTime();

        System.out.println("Removal at middle took " + (end - start) + " ns");

    }

}