package org.patrones.adapter;

public class Magician implements Enemy{

    @Override
    public void attack() {
        System.out.println("magician Attack!!");
    }

    @Override
    public void damage() {
        System.out.println("magician Attack!!");
    }
}
