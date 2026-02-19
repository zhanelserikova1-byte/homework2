package com.narxoz;

import com.narxoz.rpg.enemies.*;

public class Main {
    public static void main(String[] args) {

        // Abstract Factory
        EnemyComponentFactory fireFactory = new FireEnemyFactory();
        EnemyComponentFactory iceFactory = new IceEnemyFactory();

        // Builder + Factory Method
        Enemy fireDragon = new DragonBuilder(fireFactory)
                .setName("Inferno Dragon")
                .setHealth(60000)
                .setDamage(700)
                .setDefense(300)
                .setSpeed(50)
                .build();

        fireDragon.attack();

        // Prototype — клонируем дракона
        Enemy clonedDragon = fireDragon.clone();
        clonedDragon.attack();

        // Ещё пример с Ice
        Enemy iceDragon = new DragonBuilder(iceFactory)
                .setName("Frost Dragon")
                .setHealth(50000)
                .setDamage(600)
                .setDefense(400)
                .setSpeed(40)
                .build();

        iceDragon.attack();
    }
}