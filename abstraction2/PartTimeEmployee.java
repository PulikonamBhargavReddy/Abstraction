package com.abstraction2;

public class PartTimeEmployee extends Employee{
	int hourlyrate;
	int hoursworked;
	public PartTimeEmployee(String name, int id, int hourlyrate, int hoursworked) {
		super(name, id);
		this.hourlyrate = hourlyrate;
		this.hoursworked = hoursworked;
	}
	@Override
	void calculateSalary() {
		int salary = hoursworked*hourlyrate;
		System.out.println("Calculating Salary:"+salary);
		
		// TODO Auto-generated method stub
		
	}
	

}
