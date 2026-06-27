package com.ankush;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
		public static void main(String[] args) {
			LinkedHashMap<Integer, String> names = new LinkedHashMap<Integer, String>();
			names.put(101, "Vishal");
			names.put(102, "Niteen");
			names.put(103, "Vishal");
			names.put(104, "Anand");
			names.put(105,"Vaibhav");
			System.out.println(names);
		}

}
