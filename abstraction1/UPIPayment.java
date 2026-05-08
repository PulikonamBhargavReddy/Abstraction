package com.abstraction1;

public class UPIPayment extends Payment{
	void processPayment() {
	    System.out.println("Processing UPI payment");
	}

	void validateTransaction() {
	    System.out.println("Validating UPI details");
	}

	@Override
	void validTransaction() {
		System.out.println("Generated transaction ID: 987654321");
		
	}

}
