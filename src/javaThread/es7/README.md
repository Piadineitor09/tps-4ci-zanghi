# Esercizio 07 – Saluti

[Codice dell'esercizio](Saluti.java)

1. L'ordine complessivo delle righe può cambiare a ogni esecuzione. La JVM e il
   sistema operativo pianificano i thread e non garantiscono quale verrà
   eseguito per primo.
2. Sì. Ogni thread esegue il proprio ciclo in ordine, da 1 a 5. Gli altri thread
   possono intervenire tra due stampe, ma non cambiano l'ordine del ciclo.
3. Senza la pausa casuale i thread non si sospendono volontariamente: le righe
   possono uscire più rapidamente e in sequenze più lunghe dello stesso thread.
   L'ordine tra thread resta comunque non deterministico.
