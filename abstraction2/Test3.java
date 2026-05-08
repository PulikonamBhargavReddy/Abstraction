package com.abstraction2;

public class Test3 {

	public static void main(String[] args) {
		   Employee e1 = new FullTimeEmployee("John Doe", 12345, 50000, 10000);
	        e1.calculateSalary();
	        e1.applyLeaves();
	        e1.getDetails();

	        System.out.println();

	        Employee e2 = new PartTimeEmployee("Jane Smith", 67890, 20, 15);
	        e2.calculateSalary();
	        e2.applyLeaves();
	        e2.getDetails();

	        System.out.println();

	        Employee e3 = new Freelancer("Alice Johnson", 54321, 5000);
	        e3.calculateSalary();
	        e3.applyLeaves();
	        e3.getDetails();

	}

}
