package org.patrones.bridge.fighter;

public class ArcherFighterImpl implements Fighter{

    @Override
    public void attack() {
        System.out.println("archer attack!!!");
    }

    @Override
    public void protect() {
        System.out.println("archer protect!!!");
    }
}
