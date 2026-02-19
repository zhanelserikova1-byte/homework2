package com.narxoz.rpg.enemies;

import java.util.List;

public abstract class BaseEnemy implements Enemy {
    protected String name;
    protected int health;
    protected int damage;
    protected int defense;
    protected int speed;
    protected List<String> abilities;
    protected String lootTable;
    protected String aiBehavior;

    public Enemy clone() {
        try {
            return (Enemy) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed");
        }
    }
}
