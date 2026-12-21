package javaThread.es7;

import java.util.concurrent.ThreadLocalRandom;

class Saluti {

    public static void main(String[] args) throws InterruptedException {
        Runnable saluta = () -> {
            String nome = Thread.currentThread().getName();
            for (int n = 1; n <= 5; n++) {
                System.out.println("Ciao da " + nome + " (" + n + ")");
                try {
                    Thread.sleep(ThreadLocalRandom.current().nextInt(50, 301));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Thread anna = new Thread(saluta, "Anna");
        Thread bruno = new Thread(saluta, "Bruno");
        Thread carla = new Thread(saluta, "Carla");

        anna.start();
        bruno.start();
        carla.start();

        anna.join();
        bruno.join();
        carla.join();

        System.out.println("Tutti salutati");
    }
}
