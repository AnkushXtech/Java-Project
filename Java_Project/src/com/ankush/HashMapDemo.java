package com.ankush;

import java.util.HashMap;

public class HashMapDemo {
public static void main(String[] args) {
	HashMap<Integer, String> names = new HashMap<Integer, String>();
	names.put(101, "Vishal");
	names.put(102, "Niteen");
	names.put(103, "Vishal");
	names.put(104, "Anand");
	names.put(105,"Vaibhav");
	System.out.println(names);
}
}
