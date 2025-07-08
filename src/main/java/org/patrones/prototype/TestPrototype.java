package org.patrones.prototype;

public class TestPrototype {

    public static void main(String[] args) {
        Warrior warrior1 = new Warrior(100, 100, 100);
        Warrior warrior2 = (Warrior) warrior1.clone();
        System.out.println(warrior1);
        System.out.println(warrior2);
        System.out.println("===========================");
        warrior2.setHealth(0);
        System.out.println(warrior1);
        System.out.println(warrior2);
        System.out.println("===========================");
        Magician magician1 = new Magician(100, 100, 100);
        Magician magician2 = (Magician) magician1.clone();
        System.out.println(magician1);
        System.out.println(magician2);
        System.out.println("===========================");
        magician2.setHealth(0);
        System.out.println(magician1);
        System.out.println(magician2);
    }
}
