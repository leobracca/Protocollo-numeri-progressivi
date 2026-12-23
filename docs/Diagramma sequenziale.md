```mermaid
sequenceDiagram
    participant Client
    participant Server

    Note over Client, Server: Richiesta nuovo numero (N)
    Client->>Server: N\n
    Server-->>Client: K\1\n

    Note over Client, Server: Richiesta numero corrente (C)
    Client->>Server: C\n
    Server-->>Client: K\0\n

    Note over Client, Server: Avanzamento coda (P)
    Client->>Server: P\n
    Server-->>Client: K\1\n

    Note over Client, Server: Comando non valido (E)
    Client->>Server: X\n
    Server-->>Client: E\COMANDO_NON_VALIDO\n
```


