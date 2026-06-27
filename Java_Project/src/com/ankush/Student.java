package com.ankush;

public class Student {
	
	Student() {
		System.out.println("Hello I am a student");
	}
	
	Student(String name) {
		System.out.println("Hello :" + name);
	}
	
	Student(int age) {
		System.out.println("Age :" + age);
	}
	
	public static void main(String args[]) {
		
		Student obj1 = new Student();
		Student obj2 = new Student("Niteen");
		Student obj3 = new Student(20);
	}

}