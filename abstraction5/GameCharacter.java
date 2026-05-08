package com.abstraction5;

abstract class GameCharacter {
	String name;
	int level;
	int healthPoints;
	public GameCharacter(String name, int level, int healthPoints) {
		super();
		this.name = name;
		this.level = level;
		this.healthPoints = healthPoints;
	}
	abstract void attack();
	
	void chooseTarget(){
		System.out.println("Target selected.");
		
	}
	void animateAttack() {
		System.out.println("Attack animaton played");
	}
	

}
