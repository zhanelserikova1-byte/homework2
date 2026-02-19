package com.narxoz.rpg.enemies;

import java.util.List;

public interface EnemyComponentFactory {
    List<String> createAbilities();
    String createLootTable();
    String createAIBehavior();
}
