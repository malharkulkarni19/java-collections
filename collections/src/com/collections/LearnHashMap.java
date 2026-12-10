package com.collections;

import java.util.HashMap;
import java.util.Map;

public class LearnHashMap {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(1, "Rakesh");   //to add value in hashmap
        students.put(3, "Prasad");
        students.put(4, "Sandeep");
        students.put(2, "Ram");

        students.put(2, "Pramod");  //not an error, will update the value

        System.out.println(students);
        if(!students.containsKey(3)) {
            students.put(3, "Akhil");
        }

        System.out.println(students.containsValue("Rakesh")); // check if the value is present
        System.out.println(students.isEmpty());  //check if the map is empty or not

        students.putIfAbsent(4, "Naveen");  //add only if the value is not present in map

        for(Map.Entry<Integer, String> e : students.entrySet()){
            System.out.println(e.getKey() + " = " + e.getValue());  //iterate for key and value seprate on each line
            //System.out.println();
        }
    }
}
