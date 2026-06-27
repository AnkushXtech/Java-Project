package com.ankush;

import java.util.Scanner;

public class info {
	public static void main(String[]args) {	
		
		Scanner sc = new Scanner(System.in);
		System.err.println("Enter Your Name");
		String name = sc .nextLine();
		System.err.println("Hello" + name);
		sc.close();
	}
}
