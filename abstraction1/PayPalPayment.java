package com.abstraction1;

abstract class PayPalPayment extends Payment {
	void processPayment() {
	    System.out.println("Processing PayPal payment.");
	}

	void validateTransaction() {
	    System.out.println("Validating email and authentication token.");
	}

	@Override
	void validTransaction() {
		System.out.println("Generated transaction ID: 987654321");
		
	}
	

}
 class main {
    public main(final String[] args) {

        Payment p = new CreditCardPayment();

        p.processPayment();
        p.validTransaction();
        p.generateTransactionId();
    }
}

