package com.abstraction5;

 class Warrior extends GameCharacter{
	 String weaponType;

	 public Warrior(String name, int level, int healthPoints, String weaponType) {
		super(name, level, healthPoints);
		this.weaponType = weaponType;
	 }

	 @Override
	 void attack() {
		System.out.println("Performing melee attack with Sword.");
		
	 }
	 
	 

}
