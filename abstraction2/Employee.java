package com.abstraction2;

abstract class Employee {
	String name;
	int id;
	
	public Employee(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	abstract void calculateSalary();
	void applyLeaves() {
		System.out.println("Leave applied successfully");
	}
	void getDetails() {
		System.out.println("Employee Details:"+name+id);
	}
	
}
