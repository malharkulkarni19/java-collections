package com.collections;

import java.util.ArrayDeque;

public class LearnArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> numbers = new ArrayDeque<>();

        numbers.offer(22);
        numbers.offerFirst(11);  //add element in first
        numbers.offerLast(33);  //add element in last
        numbers.offer(44);
        numbers.offer(55);

        System.out.println("ArrayDeque -> " + numbers);

        numbers.poll();
        System.out.println("Removing -> " + numbers.peekFirst());
        System.out.println("Removing -> " + numbers.peekLast());

        numbers.pollFirst();
        System.out.println("New ArrayDeque -> " + numbers);

        numbers.pollLast();
        System.out.println("New ArrayDeque -> " + numbers);
    }
}
