package javaThread.es2;

class CinqueDownload {

    /**
     * Simula il download di un file che dura ms millisecondi.
     */
    static void scarica(String file, int ms) {
        System.out.println("Inizio " + file);
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Fine   " + file);
    }

    public static void main(String[] args) throws InterruptedException {
        String[] file = {"foto.jpg", "video.mp4", "testo.pdf", "musica.mp3", "archivio.zip"};
        int[] durata = {800, 1200, 500, 2000, 1500};

        // 1) versione sequenziale: misura il tempo
        System.out.println("=== Versione sequenziale ===");
        long t0 = System.currentTimeMillis();
        for (int i = 0; i < file.length; i++) {
            scarica(file[i], durata[i]);
        }
        System.out.println("Tempo totale: " + (System.currentTimeMillis() - t0) + " ms\n");

        // 2) versione concorrente: crea un thread per file, avviali tutti,
        System.out.println("=== Versione concorrente (un thread per download) ===");
        t0 = System.currentTimeMillis();
        Thread[] thread = new Thread[file.length];
        for (int i = 0; i < file.length; i++) {
            final int k = i;                      // le lambda vogliono variabili "effettivamente final"
            thread[i] = new Thread(() -> scarica(file[k], durata[k]), "download-" + k);
            thread[i].start();                    // parte SUBITO, il main prosegue
        }

        //    poi attendili tutti con join() e misura il tempo
        for (Thread t : thread) {
            t.join();                             // il main aspetta che tutti abbiano finito
        }
        System.out.println("Tempo totale: " + (System.currentTimeMillis() - t0) + " ms");
    }
}
