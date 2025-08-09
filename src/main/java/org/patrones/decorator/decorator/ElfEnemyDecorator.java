package org.patrones.decorator.decorator;

import org.patrones.decorator.Enemy;

public class ElfEnemyDecorator extends EnemyDecorator{

    public ElfEnemyDecorator(Enemy enemy) {
        super(enemy);
    }

    @Override
    public void attack() {
        super.attack();
        System.out.println("Elf attack");
    }
}
