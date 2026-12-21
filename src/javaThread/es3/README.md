# Esercizio 03 – Elenco dei thread

[Codice dell'esercizio](ElencoThread.java)

I tre thread `pigro-1`, `pigro-2` e `pigro-3` risultano normalmente in stato
`TIMED_WAITING`, perché sono dentro `Thread.sleep(2000)`. Lo stato indica che
sono vivi ma in attesa che scada il tempo di sospensione.

Gli altri thread elencati non sono stati creati esplicitamente dal programma:
`main` viene avviato dalla JVM e gli altri sono thread di servizio della JVM.
Il flag daemon dipende dal thread; nell'output del programma si può vedere, per
esempio, che `main` non è daemon, mentre `Reference Handler`, `Finalizer` e
`Signal Dispatcher` normalmente lo sono. I nomi e i thread presenti possono
variare tra versioni e implementazioni della JVM.

`Reference Handler` gestisce i riferimenti in attesa di essere elaborati e
inseriti nelle rispettive code di riferimenti.
