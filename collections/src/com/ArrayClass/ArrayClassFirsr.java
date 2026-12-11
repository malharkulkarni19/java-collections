package com.ArrayClass;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayClassFirsr {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5,6,7,8};
        int index = Arrays.binarySearch(numbers, 6);

        System.out.println("The number 4 is present at index is -> " + index);

        int[] list = {4,3,6,1,9,7,2,8,3};
        Arrays.sort(list);

        for(int i: list){
            System.out.print(i + " ");
        }
    }
}
