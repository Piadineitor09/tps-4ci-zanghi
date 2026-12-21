## Esercizio 01 – Processo o thread?

| Caso | Scelta   | Motivazione                                                                                                           |
|------|----------|-----------------------------------------------------------------------------------------------------------------------|
| a    | Processi | Isolamento: un errore in una scheda non deve bloccare le altre schede del browser.                                    |
| b    | Thread   | Dati: l’editor di testo e il salvataggio automatico lavorano sugli stessi dati in memoria.                            |
| c    | Thread   | Costo: il server web deve rispondere a molti client contemporaneamente, quindi i thread sono più efficienti.          |
| d    | Processi | Programma: il compilatore e il linker sono programmi diversi, quindi è meglio usare processi separati.                |
| e    | Thread   | Costo: il videogioco deve calcolare fisica, audio e grafica 60 volte al secondo, quindi i thread sono più efficienti. |
