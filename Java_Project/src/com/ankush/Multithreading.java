package com.ankush;


class BoilWater extends Thread{
	public void run () {
		System.out.println("Boiling Water");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Water is Ready. \n");
	}
}

class BoilMilk extends Thread{
	public void run () {
		System.out.println("Boiling Milk");
		try {
		Thread.sleep(5000);
		}catch (InterruptedException e) {
			throw new RuntimeException (e);
		}
		
		System.out.println("Milk is Ready. \n");
	}
}

class GrindCoffee extends Thread {
	
	public void run() {
		System.out.println("Grinding coffee beans...");
		
		try {
			Thread.sleep(5000);
		}catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Coffee Powder is ready.\n");
	}

	public void start() {
		// TODO Auto-generated method stub
		
	}
}


public class Multithreading {
public static void main (String[] args) {
	BoilWater water = new BoilWater();
	BoilMilk milk = new BoilMilk();
	GrindCoffee coffee = new GrindCoffee();
	
	water.start();
    try {
    	milk.join();
    }catch (InterruptedException e) {
    	e.printStackTrace();
    }
    
    milk.start();
    
    try {
    	milk.join();
    }catch (InterruptedException e) {
    	e.printStackTrace();
    }
    
    coffee.start();
    
    try {
    	coffee.join();
    }catch (InterruptedException e) {
    	e.printStackTrace();
    }
    
    System.out.println("Coffee is Ready ");
      
}
	
}
