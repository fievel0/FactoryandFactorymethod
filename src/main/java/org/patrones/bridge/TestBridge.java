package org.patrones.bridge;

import org.patrones.bridge.enemy.Archer;
import org.patrones.bridge.enemy.Magician;
import org.patrones.bridge.enemy.Warrior;
import org.patrones.bridge.fighter.MagicianFighterImpl;
import org.patrones.bridge.fighter.WarriorFighterImpl;

public class TestBridge {
    public static void main(String[] args) {
        System.out.println("========== WARRIOR ===========");
        Warrior warrior = new Warrior();
        warrior.attack();
        warrior.protect();
        warrior.setFighter(new MagicianFighterImpl());
        warrior.attack();
        warrior.protect();

        System.out.println("========== MAGICIAN ===========");
        Magician magician = new Magician();
        magician.attack();
        magician.protect();
        magician.setFighter(new WarriorFighterImpl());
        magician.attack();
        magician.protect();

        System.out.println("========== ARCHER ===========");
        Archer archer = new Archer();
        archer.attack();
        archer.protect();
        archer.setFighter(new MagicianFighterImpl());
        archer.attack();
        archer.protect();
        archer.setFighter(new WarriorFighterImpl());
        archer.attack();
        archer.protect();

    }
}
