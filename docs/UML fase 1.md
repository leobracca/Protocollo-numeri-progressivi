```mermaid
classDiagram

direction TB

class Gestore {

    -ArrayList~ClientHandler~ clients

    -Coda coda

    +main(String[] args) void

}

class ServerSocket {

    +ServerSocket(int port)

    +accept() Socket

}

class Thread {

    +run() void

    +start() void

}

class Socket {

    +getInputStream() InputStream

    +getOutputStream() OutputStream

    +getInetAddress() InetAddress

}

class ClientHandler {

    -Socket client

    -MessageManager messageManager

    +ClientHandler(Socket client, Coda coda)

    +run() void

    +getMyIp() InetAddress

    +setAnswer(String answer) void

}

class MessageManager {

    -Coda coda

    -ClientHandler handler

    +MessageManager(Coda coda, ClientHandler handler)

    +manage(String msg) void

}

class Coda {

    -int ultimoEmesso

    -int numeroCorrente

    +Coda()

    +nuovoNumero() int

    +getCorrente() int

    +avanza() int

}

Gestore o-- "1" ServerSocket

Gestore o-- "0..*" ClientHandler : clients

Gestore o-- "1" Coda : coda

ClientHandler --|> Thread : is a

ClientHandler *-- "1" Socket : client

ClientHandler *-- "1" MessageManager : messageManager

MessageManager --> "1" ClientHandler : handler

MessageManager o-- "1" Coda : coda
```


