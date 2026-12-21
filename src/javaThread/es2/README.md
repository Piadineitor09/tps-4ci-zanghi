## Esercizio 02 – Cinque download

[Codice dell'esercizio](CinqueDownload.java)

| Versione | Calcolo | Tempo previsto |
|----------|---------|----------------|
| Sequenziale | 800 + 1200 + 500 + 2000 + 1500 | 6000 ms |
| Concorrente | durata del download più lungo | 2000 ms |

Il tempo misurato può differire leggermente da quello previsto per via dei tempi
di avvio dei thread e della pianificazione del sistema operativo.

Anche con un solo core la versione concorrente è più veloce perché i download
simulati passano la maggior parte del tempo in attesa (`Thread.sleep`). Quando
un thread è in attesa, il sistema operativo può eseguire gli altri. Le attese
quindi si sovrappongono, anche se le istruzioni non vengono eseguite in parallelo.
