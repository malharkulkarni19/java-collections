package com.collections;

import java.util.HashMap;
import java.util.Map;

public class LearnHashMap {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(1, "Rakesh");   //to add value in hashmap
        students.put(2, "Prasad");
        students.put(3, "Ram");

        students.put(2, "Pramod");  //not an error, will update the value

        if(!students.containsKey(3)) {
            students.put(3, "Akhil");
        }

        students.putIfAbsent(4, "Naveen");  //add only if the value is not present in map
        System.out.println(students);
    }
}
