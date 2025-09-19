package com.java.collection;

import java.util.*;

/**
* This class demonstrates the usage of TreeMap in Java
* with all available constructors and important scenarios.
*/
public class TreeMapExamples {
 
    public static void main(String[] args) {
 
        // ===============================
        // 🔹 1. TreeMap Basics
        // ===============================
 
        // TreeMap stores key-value pairs in ascending natural order of keys.
        // It implements NavigableMap (which extends SortedMap).
        // Keys must be Comparable or use a Comparator.
 
        // Homogeneous: Using String as key and String as value
    	
    	
        TreeMap<String, String> tm1 = new TreeMap<>();
 
        tm1.put("Apple", "Fruit");
        tm1.put("Carrot", "Vegetable");
        tm1.put("Banana", "Fruit");
 
        System.out.println("🌿 tm1 - Natural order:");
        System.out.println(tm1); // Output: keys sorted in alphabetical order
 
        // ===============================
        // 🔹 2. TreeMap with Custom Comparator
        // ===============================
 
        // Using a Comparator to sort keys in reverse order
        TreeMap<String, String> tm2 = new TreeMap<>(Collections.reverseOrder());
 
        tm2.put("Apple", "Fruit");
        tm2.put("Carrot", "Vegetable");
        tm2.put("Banana", "Fruit");
 
        System.out.println("🌿 tm2 - Reverse order:");
        System.out.println(tm2);
 
        // ===============================
        // 🔹 3. TreeMap Constructor with Another Map
        // ===============================
 
        // Create a TreeMap by copying another map
        TreeMap<String, String> tm3 = new TreeMap<>(tm2);
 
        System.out.println("🌿 tm3 - Copy of tm2:");
        System.out.println(tm3);
 
        // ===============================
        // 🔹 4. TreeMap Constructor with SortedMap
        // ===============================
 
        SortedMap<String, String> sortedMap = new TreeMap<>();
        sortedMap.put("Dog", "Animal");
        sortedMap.put("Cat", "Animal");
 
        TreeMap<String, String> tm4 = new TreeMap<>(sortedMap);
 
        System.out.println("🌿 tm4 - From SortedMap:");
        System.out.println(tm4);
 
        // ===============================
        // 🔹 5. Duplicate Key Scenario
        // ===============================
 
        // If the same key is inserted again, it replaces the old value
        tm1.put("Apple", "Healthy Fruit");
 
        System.out.println("🌿 tm1 after updating 'Apple':");
        System.out.println(tm1);
 
        // ===============================
        // 🔹 6. Null Key/Value Handling
        // ===============================
 
        // TreeMap does NOT allow null keys (NullPointerException)
        // But it allows multiple null values
 
        TreeMap<String, String> tm5 = new TreeMap<>();
        tm5.put("One", null);
        tm5.put("Two", null);
 
        System.out.println("🌿 tm5 - With null values:");
        System.out.println(tm5);
 
        // Uncommenting the line below will throw NullPointerException
        //tm5.put(null, "NullKey"); // ❌ Null keys not allowed
 
        // ===============================
        // 🔹 7. Access Methods
        // ===============================
 
        System.out.println("🔍 Get value for 'Banana': " + tm1.get("Banana"));
        System.out.println("❓ Contains key 'Carrot': " + tm1.containsKey("Carrot"));
        System.out.println("❓ Contains value 'Vegetable': " + tm1.containsValue("Vegetable"));
        System.out.println("📏 Size of tm1: " + tm1.size());
 
        // ===============================
        // 🔹 8. NavigableMap Features
        // ===============================
 
        // TreeMap provides navigation methods because it implements NavigableMap
        System.out.println("🔼 First Key: " + tm1.firstKey());
        System.out.println("🔽 Last Key: " + tm1.lastKey());
        System.out.println("➡ Higher Key than 'Banana': " + tm1.higherKey("Banana"));
        System.out.println("⬅ Lower Key than 'Carrot': " + tm1.lowerKey("Carrot"));
 
        // ===============================
        // 🔹 9. Entry Set and Key Set
        // ===============================
 
        System.out.println("🗝 Key Set:");
        for (String key : tm1.keySet()) {
            System.out.println(key);
        }
 
        System.out.println("📝 Entry Set:");
        for (Map.Entry<String, String> entry : tm1.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
 
        // ===============================
        // 🔹 10. Clearing and Removing
        // ===============================
 
        tm1.remove("Banana");
        System.out.println("🌿 tm1 after removing 'Banana':");
        System.out.println(tm1);
 
        tm1.clear();
        System.out.println("🌿 tm1 after clear():");
        System.out.println(tm1); // Should print empty map
    }
}