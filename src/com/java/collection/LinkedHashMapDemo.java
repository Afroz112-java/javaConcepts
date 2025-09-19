package com.java.collection;

import java.util.*;
 
/**
* Purpose: Demonstrate all basic operations of LinkedHashMap
*/

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
 
        // --- Put & PutIfAbsent ---
        linkedHashMap.put(5, "Mango");
        linkedHashMap.put(1, "Apple");
        linkedHashMap.put(2, "Banana");
        linkedHashMap.put(3, "Mango");
        linkedHashMap.put(4, "Mango");
        
        System.out.println(linkedHashMap);
 
        // --- Get & Contains ---
        System.out.println("Get(2): " + linkedHashMap.get(2));
        System.out.println("ContainsKey(3): " + linkedHashMap.containsKey(3));
        System.out.println("ContainsValue('Orange'): " + linkedHashMap.containsValue("Orange"));
 
        // --- Iteration (keySet) ---
        System.out.println("\nIterating using keySet():");
        for (Integer key : linkedHashMap.keySet()) {
            System.out.println("Key: " + key + ", Value: " + linkedHashMap.get(key));
        }
 
        // --- Iteration (values) ---
        System.out.println("\nIterating using values():");
        for (String value : linkedHashMap.values()) {
            System.out.println(value);
        }
 
        // --- Iteration (entrySet) ---
        System.out.println("\nIterating using entrySet():");
        for (Map.Entry<Integer, String> entry : linkedHashMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
 
        // --- Update / Replace ---
        linkedHashMap.replace(1, "Green Apple");
 
        // --- Remove ---
        linkedHashMap.remove(3);
 
        // --- ReplaceAll ---
        linkedHashMap.replaceAll((k, v) -> v + " ✅");
 
        // --- Null handling ---
        linkedHashMap.put(null, "NullKey"); // 1 null key allowed
        linkedHashMap.put(5, null);         // multiple null values allowed
 
        // --- Size & Clear ---
        System.out.println("\nSize before clear: " + linkedHashMap.size());
        linkedHashMap.clear();
        System.out.println("Size after clear: " + linkedHashMap.size());
    }
}
