package javaThread.es3;

class ElencoThread {

    public static void main(String[] args) throws InterruptedException {
        Thread[] pigri = new Thread[3];

        for (int i = 0; i < pigri.length; i++) {
            final int numero = i + 1;
            pigri[i] = new Thread(() -> {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "pigro-" + numero);
            pigri[i].start();
        }

        Thread.sleep(100);

        for (Thread thread : Thread.getAllStackTraces().keySet()) {
            System.out.printf("%-25s %-15s daemon=%b%n",
                    thread.getName(),
                    thread.getState(),
                    thread.isDaemon());
        }

        for (Thread thread : pigri) {
            thread.join();
        }
    }
}
