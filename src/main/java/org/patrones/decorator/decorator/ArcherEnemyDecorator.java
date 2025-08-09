package org.patrones.decorator.decorator;

import org.patrones.decorator.Enemy;

public class ArcherEnemyDecorator extends EnemyDecorator {


    public ArcherEnemyDecorator(Enemy enemy) {
        super(enemy);
    }

    @Override
    public void attack() {
        super.attack();
        System.out.println("Archer attack!!!");
    }
}
