package com.abstraction5;

 class Mage extends GameCharacter {
	 String spellType;

	 public Mage(String name, int level, int healthPoints, String spellType) {
		super(name, level, healthPoints);
		this.spellType = spellType;
	 }

	 @Override
	 void attack() {
		System.out.println("Casting spell: Fireball.");
		
	 }
	 
	 

}
