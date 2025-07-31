package org.patrones.bridge.enemy;

import org.patrones.bridge.fighter.ArcherFighterImpl;
import org.patrones.bridge.fighter.Fighter;

public class Archer extends Enemy {
    public Archer() {
        setFighter(new ArcherFighterImpl());
    }

    @Override
    public int getHealth() {
        return super.getHealth();
    }

    @Override
    public Enemy setHealth(int health) {
        return super.setHealth(health);
    }


    public void attack() {
        System.out.println("archer: ");
        getFighter().attack();
    }

    public void protect() {
        System.out.println("archer: ");
        getFighter().protect();
    }

    @Override
    public Fighter getFighter() {
        return super.getFighter();
    }

    @Override
    public Enemy setFighter(Fighter fighter) {
        return super.setFighter(fighter);
    }
}
