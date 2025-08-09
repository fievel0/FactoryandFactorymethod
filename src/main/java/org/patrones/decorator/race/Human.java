package org.patrones.decorator.race;

import org.patrones.decorator.Enemy;

public class Human implements Enemy {


    @Override
    public void attack() {
        System.out.println("Human attack");
    }
}
