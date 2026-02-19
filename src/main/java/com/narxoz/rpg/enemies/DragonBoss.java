package com.narxoz.rpg.enemies;

public class DragonBoss extends BaseEnemy {

    public void attack() {
        System.out.println(name + " attacks with abilities: " + abilities);
    }

    public void takeDamage(int damage) {
        int finalDamage = damage - defense;
        health -= finalDamage;
        System.out.println(name + " takes " + finalDamage + " damage, remaining HP: " + health);
    }
}
