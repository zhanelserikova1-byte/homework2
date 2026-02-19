package com.narxoz.rpg.enemies;

public abstract class EnemyBuilder {
    protected BaseEnemy enemy;

    public EnemyBuilder setName(String name) {
        enemy.name = name;
        return this;
    }

    public EnemyBuilder setHealth(int health) {
        enemy.health = health;
        return this;
    }

    public EnemyBuilder setDamage(int damage) {
        enemy.damage = damage;
        return this;
    }

    public EnemyBuilder setDefense(int defense) {
        enemy.defense = defense;
        return this;
    }

    public EnemyBuilder setSpeed(int speed) {
        enemy.speed = speed;
        return this;
    }

    public abstract Enemy build(); // Factory Method
}
