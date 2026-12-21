package javaThread.es8;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

class Dispositivo {
    private final String nome;
    private boolean acceso = false;

    Dispositivo(String nome) {
        this.nome = nome;
    }

    String getNome() {
        return nome;
    }

    void accendi() {
        acceso = true;
        log("acceso");
    }

    void spegni() {
        acceso = false;
        log("spento");
    }

    boolean isAcceso() {
        return acceso;
    }

    void log(String messaggio) {
        System.out.println("[" + nome + "] " + messaggio);
    }
}

class Sensore extends Dispositivo implements Runnable {

    Sensore(String nome) {
        super(nome);
    }

    @Override
    public void run() {
        if (!isAcceso()) {
            log("non posso misurare: sono spento");
            return;
        }

        for (int misura = 1; misura <= 5; misura++) {
            double temperatura = 18.0
                    + ThreadLocalRandom.current().nextDouble() * 7.0;
            log(String.format(Locale.ITALY,
                    "%.1f °C (letta da %s)",
                    temperatura,
                    Thread.currentThread().getName()));
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Sensore cucina = new Sensore("cucina");
        Sensore salotto = new Sensore("salotto");
        Lampada lampada = new Lampada("lampada");

        cucina.accendi();
        salotto.accendi();

        Thread tCucina = new Thread(cucina, "t-cucina");
        Thread tSalotto = new Thread(salotto, "t-salotto");

        tCucina.start();
        tSalotto.start();
        tCucina.join();
        tSalotto.join();

        List<Dispositivo> dispositivi = List.of(cucina, salotto, lampada);
        for (Dispositivo dispositivo : dispositivi) {
            dispositivo.spegni();
        }
    }
}

class Lampada extends Dispositivo {

    Lampada(String nome) {
        super(nome);
    }
}
