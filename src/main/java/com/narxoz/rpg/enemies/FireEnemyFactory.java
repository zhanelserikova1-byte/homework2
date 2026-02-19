package com.narxoz.rpg.enemies;

import java.util.Arrays;
import java.util.List;

public class FireEnemyFactory implements EnemyComponentFactory {

    public List<String> createAbilities() {
        return Arrays.asList("Fire Breath", "Flame Strike");
    }

    public String createLootTable() {
        return "Fire Sword, Lava Armor";
    }

    public String createAIBehavior() {
        return "Aggressive";
    }
}
