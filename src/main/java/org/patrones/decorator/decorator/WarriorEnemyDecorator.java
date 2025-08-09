package org.patrones.decorator.decorator;

import org.patrones.decorator.Enemy;

public class WarriorEnemyDecorator extends EnemyDecorator{

    public WarriorEnemyDecorator(Enemy enemy) {
        super(enemy);
    }

    @Override
    public void attack() {
        super.attack();
        System.out.println("Warrior Attack");
    }
}
