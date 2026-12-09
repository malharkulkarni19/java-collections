package com.collections;

import java.util.Comparator;
import java.util.PriorityQueue;

public class LearnPriporityQueue {
    public static void main(String[] args) {
        PriorityQueue<String> gamers = new PriorityQueue<>();

        gamers.offer("Dynamo");
        gamers.offer("Scout");
        gamers.offer("Mortal");
        gamers.offer("Kronten");
        gamers.offer("Snax");

        System.out.println("All gamers -> " + gamers); //returns but alphabetically

        System.out.println(gamers.poll());
        System.out.println("All gamers -> " + gamers);

        //If you have to use this queue in reverse order, use following

        PriorityQueue<String> gamersReverse = new PriorityQueue<>(Comparator.reverseOrder());

        gamersReverse.offer("Dynamo");
        gamersReverse.offer("Scout");
        gamersReverse.offer("Mortal");
        gamersReverse.offer("Kronten");
        gamersReverse.offer("Snax");

        System.out.println("All gamers -> " + gamersReverse); //returns but alphabetically

        System.out.println(gamersReverse.poll());
        System.out.println("All gamers -> " + gamersReverse);
    }
}
