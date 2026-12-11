package com.ArrayClass;

import java.util.*;

public class LearnCollectionClass {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(21);
        list.add(31);
        list.add(43);
        list.add(52);
        list.add(12);
        list.add(76);
        list.add(83);

        System.out.println("Smallest elemment -> " + Collections.min(list));
        System.out.println("Largest elemment -> " + Collections.max(list));
        System.out.println(Collections.frequency(list, 12));

        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
        Collections.sort(list, Comparator.reverseOrder());
        System.out.println(list);
    }
}
