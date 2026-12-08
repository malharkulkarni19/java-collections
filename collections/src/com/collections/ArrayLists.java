package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrayLists {
    public static void main(String[] args) {
        List<String> studentsName = new ArrayList<>();

        studentsName.add("Rakesh"); //add element in list
        System.out.println(studentsName);

        studentsName.add("Madan"); // add element in last
        System.out.println(studentsName);

        studentsName.add(1, "Jethalal"); //add at specific index
        System.out.println(studentsName);

        List<String> newList = new ArrayList<>();
        newList.add("Sampad");
        newList.add("Girish");

        studentsName.addAll(newList); //adds a completely newly created list
        System.out.println(studentsName);

        System.out.println(studentsName.get(3)); //get the elemnet at the specific index

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(60);
        numbers.add(70);

        numbers.remove(1);  //removes element at this index
        System.out.println(numbers);

        numbers.set(1, 200);
        System.out.println(numbers);

        System.out.println(numbers.contains(200));

        //iterate the list
        for(Integer element: numbers){
            System.out.println("The list item is -> " + element);
        }
        numbers.clear(); //removes all numbers
        System.out.println(numbers);

    }
}
