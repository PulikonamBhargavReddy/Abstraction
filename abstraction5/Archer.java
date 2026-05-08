package com.abstraction5;

 class Archer extends GameCharacter{
	 String arrowType;

	 public Archer(String name, int level, int healthPoints, String arrowType) {
		super(name, level, healthPoints);
		this.arrowType = arrowType;
	 }

	 @Override
	 void attack() {
		System.out.println("Shooting arrow: Elven Arrow.");
		
	 }
	 
	 

}
