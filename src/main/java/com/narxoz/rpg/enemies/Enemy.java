package com.narxoz.rpg.enemies;

public interface Enemy extends Cloneable {
    void attack();
    void takeDamage(int damage);
    Enemy clone();
}
