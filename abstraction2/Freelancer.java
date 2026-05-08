package com.abstraction2;

public class Freelancer extends Employee{
	public Freelancer(String name, int id, int projectPayment) {
		super(name, id);
		this.projectPayment = projectPayment;
	}

	int  projectPayment;

	@Override
	void calculateSalary() {
		System.out.println("Calculating salary:Project Payment=50000");
		// TODO Auto-generated method stub
		
	}
	

}
