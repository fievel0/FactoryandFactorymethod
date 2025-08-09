package org.patrones.decorator.race;

import org.patrones.decorator.Enemy;

public class Orc implements Enemy {

    @Override
    public void attack() {
        System.out.println("Orc attack");
    }
}
