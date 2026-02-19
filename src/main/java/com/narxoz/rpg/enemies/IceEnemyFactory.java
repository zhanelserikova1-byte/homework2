package com.narxoz.rpg.enemies;

import java.util.Arrays;
import java.util.List;

public class IceEnemyFactory implements EnemyComponentFactory {

    public List<String> createAbilities() {
        return Arrays.asList("Ice Blast", "Freeze");
    }

    public String createLootTable() {
        return "Ice Staff, Frost Shield";
    }

    public String createAIBehavior() {
        return "Defensive";
    }
}
