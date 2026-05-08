package com.abstraction5;

public class Test5 {

	public static void main(String[] args) {
		Warrior w= new Warrior("Conan", 5, 100, "Sword");
		w.attack();
		w.chooseTarget();
		w.animateAttack();
		
		System.out.println("---------");
		
		Mage m= new Mage("Gandalf", 7, 120, "Fireball");
		m.attack();
		m.chooseTarget();
		m.animateAttack();
		
		System.out.println("-----------");
		
		Archer a=new Archer("Legolas", 8, 110,"Elven Arrow");
		a.attack();
		a.chooseTarget();
		a.animateAttack();

	}

}
