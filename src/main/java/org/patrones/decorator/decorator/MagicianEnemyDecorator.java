package org.patrones.decorator.decorator;

import org.patrones.decorator.Enemy;

public class MagicianEnemyDecorator extends EnemyDecorator{


    public MagicianEnemyDecorator(Enemy enemy) {
        super(enemy);

    }

    @Override
    public void attack() {
        super.attack();
        System.out.println("Magician attack");
    }
}
