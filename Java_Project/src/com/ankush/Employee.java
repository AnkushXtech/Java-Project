package com.ankush;

public class Employee {
	private int EmployeeID;
	private String EmployeeName;
	private double Salary;
	public int getEmployeeID() {
		return EmployeeID;
	}
	public void setEmployeeID(int employeeID) {
		EmployeeID = employeeID;
	}
	public String getEmployeeName() {
		return EmployeeName;
	}
	public void setEmployeeName(String employeeName) {
		EmployeeName = employeeName;
	}
	public double getSalary() {
		return Salary;
	}
	public void setSalary(double salary) {
		Salary = salary;
	}
			
	 public static void main (String [] args) {
		 
		 Employee emp = new Employee ();
		 
		 emp.setEmployeeID(123);
		 emp.setEmployeeName("Niteen");
		 emp.setSalary(25000);
		 
		 System.out.println("---Employee Details---");
		 System.out.println("employeeID");
		 System.out.println("employeeName");
		 System.out.println("salary");
		 
	 }
}


