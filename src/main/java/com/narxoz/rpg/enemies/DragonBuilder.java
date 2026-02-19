package com.narxoz.rpg.enemies;

public class DragonBuilder extends EnemyBuilder {

    private EnemyComponentFactory factory;

    public DragonBuilder(EnemyComponentFactory factory) {
        this.factory = factory;
        this.enemy = new DragonBoss();
    }

    public Enemy build() {
        enemy.abilities = factory.createAbilities();
        enemy.lootTable = factory.createLootTable();
        enemy.aiBehavior = factory.createAIBehavior();
        return enemy; // Factory Method возвращает объект
    }
}
