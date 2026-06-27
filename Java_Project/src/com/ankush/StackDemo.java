package com.ankush;

import java.util.Stack;

public class StackDemo {
	
	public static void main (String [] args) {
		Stack<String> books = new Stack<>();

        books.push("Java");
        books.push("Python");
        books.push("C++");

        System.out.println("Books in Stack:" + books);
        
        System.out.println("Top Book:" + books.peek());
        
        System.out.println("Removed Book:" + books.pop());
        
        System.out.println("Remaining Books:" + books); 
        
	}

}
