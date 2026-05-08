package com.abstraction;

 abstract class Vehicle{
	String modelName;
	String vehicleNumber;
	String company;
	
	
  Vehicle(String modelName, String vehicleNumber, String company) {
		
		this.modelName = modelName;
		this.vehicleNumber = vehicleNumber;
		this.company = company;
		
		
		
		}
  abstract void startEngine();
	void fuelType() {
	    System.out.println("Petrol");
	}
	
	
	
}

public class Test1 {

	public static void main(String[] args) {
		Car car = new Car("Toyota Camry", "ABC123", "Toyota", 4, true);
		car.startEngine();
		car.fuelType();
		Bike bike = new Bike("Yamaha R1", "XYZ789", "Yamaha", false);
		bike.startEngine();
		bike.fuelType();
		Truck truck = new Truck("Volvo FH", "DEF456", "Volvo", 20000);
		truck.startEngine();
		truck.fuelType();

	}

}
