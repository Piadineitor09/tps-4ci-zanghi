# Esercizio 08 – Un sensore è già un dispositivo

Esempio di ereditarietà singola: `Sensore` estende `Dispositivo` e implementa
`Runnable`, mentre `Lampada` estende soltanto `Dispositivo`. Sensore e lampada
possono quindi essere gestiti insieme tramite `List<Dispositivo>`.
