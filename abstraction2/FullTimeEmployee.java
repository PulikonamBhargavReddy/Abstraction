package com.abstraction2;

public class FullTimeEmployee extends Employee {
	int basepay;
	int benifits;
	public FullTimeEmployee(String name, int id, int basepay, int benifits) {
		super(name, id);
		this.basepay = basepay;
		this.benifits = benifits;
	}
	@Override
	void calculateSalary() {
		int salary = basepay + benifits;
		System.out.println("Calculating Salary:"+salary);
		// TODO Auto-generated method stub
		
	}
	
	

	
	}
	


