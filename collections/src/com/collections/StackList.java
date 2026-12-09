package com.collections;

import java.util.Stack;

public class StackList {
    public static void main(String[] args) {
        Stack<String> animals = new Stack<>();

        animals.push("Dog"); //to add in stack
        animals.push("Cat");
        animals.push("Elephant");
        animals.push("Lion");
        animals.push("Tiger");

        System.out.println("Stack: " + animals);
        System.out.println("On Peek -> " + animals.peek());  //to get what is on peek

        animals.pop(); //to delete what presents in peek
        System.out.println("Stack: " + animals);
        System.out.println("On Peek -> " + animals.peek());
    }
}
