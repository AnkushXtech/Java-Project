package com.ankush;

import java.util.ArrayList;

public class ArrayListDemo2 {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<Integer>();

        arr.add(99);
        arr.add(97);
        arr.add(98);

        System.out.println("Initial Marks: " + arr);

        arr.set(0, 96);

        System.out.println("Final Marks: " + arr);
    }
}
