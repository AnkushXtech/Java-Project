package com.ankush;

public class Student1 {
	private String name;
	private int age;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public static void main (String[]args) {
		Student1 s = new Student1 ();
		s.setName("Niteen");
		s.setAge(21);
		
		System.out.println(s.getName());
		System.out.println(s.getAge());
	}
	

}
