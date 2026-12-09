package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueue {
    public static void main(String[] args) {
        Queue<Integer> rollNumbers = new LinkedList<>();

        rollNumbers.offer(11);  //add element as first in first out
        rollNumbers.offer(22);
        rollNumbers.offer(33);
        rollNumbers.offer(44);

        System.out.println("LinkedList: " + rollNumbers);
        System.out.println("Removed -> " + rollNumbers.poll());  //removes first item in LinkedList and returns that element
        System.out.println("LinkedList: " + rollNumbers);
        System.out.println("On peek -> " + rollNumbers.peek());  //return what is ready to move first(first in LinkedList at present)
    }
}
