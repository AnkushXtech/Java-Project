package com.ankush;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main (String [] args) {
		Queue<String> queue = new LinkedList<>();

        queue.add("Niteen");
        queue.add("Rahul");
        queue.add("Amit");

        System.out.println(queue);

    }
}
