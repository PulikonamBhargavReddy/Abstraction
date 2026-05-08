package com.abstraction1;

abstract class Payment{
	abstract void processPayment();
	abstract void validTransaction();
	
	
	void generateTransactionId() {
	    System.out.println("Transaction ID generated");
	}
}

public class Test2 {

	public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        p1.processPayment();
        p1.validTransaction();
        p1.generateTransactionId();

        System.out.println();

        Payment p2 = new UPIPayment();
        p2.processPayment();
        p1.validTransaction();
        p1.generateTransactionId();
        
	
    }

		

	}

