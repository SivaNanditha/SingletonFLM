package com;

public class Employee {
	
	private static Employee emp;
	
	private Employee() {
		
	}
	
	public static Employee getEmployee() {
		if(emp==null) {
			emp = new Employee();  //private constructors can work within the same class
		}
		return emp;
	}

}
