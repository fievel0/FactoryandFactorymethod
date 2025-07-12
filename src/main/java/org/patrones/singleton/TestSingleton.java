package org.patrones.singleton;

public class TestSingleton {
    public static void main(String[] args) {
        Thread threadFabian = new Thread(new RunFabian());
        Thread threadRafael = new Thread(new RunRafael());

        threadFabian.start();
        threadRafael.start();

    }

    static class RunFabian implements Runnable{

        @Override
        public void run(){

            Player player = Player.getPlayer("Fabián");
            System.out.println("Running Fabián: " + player);

        }
    }

    static class RunRafael implements Runnable{

        @Override
        public void run(){
            Player player = Player.getPlayer("Rafael");
            System.out.println("Running Rafael: " + player);

        }
    }
}
