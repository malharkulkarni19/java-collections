package com.collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class LearnLinkedListSet {
    public static void main(String[] args) {
        Set<Integer> rollNo = new LinkedHashSet<>();

        rollNo.add(11);
        rollNo.add(2);
        rollNo.add(41);
        rollNo.add(52);

        rollNo.add(52);  //not an error,but it will not add in set.
        System.out.println("LinkedHashSet -> " + rollNo);

        rollNo.remove(11);
        System.out.println("LinkedHashSet -> " + rollNo);

        System.out.println(rollNo.contains(11));  //false cause it is not present in set
        System.out.println(rollNo.contains(41));  // true cause it is present in set

        System.out.println(rollNo.isEmpty());  //return the set is empty or not
        System.out.println(rollNo.size());  //return how many element present in set

        rollNo.clear();  //clear the whole set
        System.out.println("LinkedHashSet -> " + rollNo);
    }
}
