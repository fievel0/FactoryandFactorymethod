package org.patrones.decorator;

import org.patrones.decorator.decorator.*;
import org.patrones.decorator.race.Elf;
import org.patrones.decorator.race.Human;
import org.patrones.decorator.race.Orc;

public class TestDecorator {

    public static void main(String[] args) {
        System.out.println(" ======== Human Warrior ========== ");
        Enemy humanWarrior = new WarriorEnemyDecorator(new Human());
        humanWarrior.attack();

        System.out.println(" ======== Human Elf Warrior ========== ");
        Enemy elfWarrior = new WarriorEnemyDecorator(new ElfEnemyDecorator(new Human()));
        elfWarrior.attack();

        System.out.println(" ======== Human Warrior Magician ========== ");
        Enemy humanWarriorMagician = new WarriorEnemyDecorator(new MagicianEnemyDecorator(new Human()));
        humanWarriorMagician.attack();

        System.out.println(" ======== Elf Archer Magician Assassin Orc========== ");
        Enemy elfArcherMagicianAssassinOrc = new AssassinEnemyDecorator(
                new ElfEnemyDecorator(
                        new MagicianEnemyDecorator(
                                new ArcherEnemyDecorator(
                                        new Orc()))));
        elfArcherMagicianAssassinOrc.attack();

    }
}
