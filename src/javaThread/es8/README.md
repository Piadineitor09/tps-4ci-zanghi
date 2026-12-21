# Esercizio 08 – Un sensore è già un dispositivo

[Codice dell'esercizio](Sensore.java)

1. `Sensore` non può estendere sia `Dispositivo` sia `Thread`: in Java una classe
   può estendere una sola classe. La virgola nella dichiarazione
   `extends Dispositivo, Thread` produce un errore di compilazione.
2. Se `Dispositivo` estendesse `Thread`, anche `Lampada` e ogni altro
   dispositivo diventerebbero thread, pur non avendone bisogno. Inoltre,
   `Dispositivo` consumerebbe l'unica superclasse disponibile alle sue
   sottoclassi. La soluzione separa il tipo di dispositivo dal compito
   concorrente.
3. `getNome()` restituisce il nome del dispositivo, mentre
   `Thread.currentThread().getName()` identifica il thread che sta eseguendo
   `run()`. `Sensore` non estende `Thread`, quindi non eredita il metodo
   `getName()`; il nome del dispositivo si ottiene con `getNome()`.
4. Si possono avviare due oggetti `Thread` diversi passando a entrambi lo
   stesso oggetto `cucina` come `Runnable`. Entrambi eseguirebbero `run()` sullo
   stesso sensore, producendo misurazioni duplicate in concorrenza. Se invece
   `Sensore` estendesse `Thread`, lo stesso oggetto thread non può essere
   avviato due volte: il secondo `start()` lancia
   `IllegalThreadStateException`.
