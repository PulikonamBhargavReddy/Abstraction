package com.abstraction1;

 class CreditCardPayment extends Payment{
	void processPayment() {
	    System.out.println("Processing credit card payment");
	}

	void validateTransaction() {
	    System.out.println("Validating card number, expiry, and CVV.");
	}

	@Override
	void validTransaction() {
		System.out.println("Generated transaction ID: 987654321");
		
	}

}
