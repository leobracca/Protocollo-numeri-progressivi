```mermaid
classDiagram

direction TB

class Server{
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
    -Sessione sessione
    +ClientHandler(Socket client, Coda coda)
    +run() void
    +getMyIp() InetAddress
    +setAnswer(String answer) void
    +getSessione() Sessione
}

class Sessione {
    -String nome
    -Integer numeroBiglietto
    +Sessione()
    +getNome() String
    +setNome(String nome) void
    +hasNome() boolean
    +getNumeroBiglietto() Integer
    +setNumeroBiglietto(Integer numeroBiglietto) void
    +hasBiglietto() boolean
    +resetBiglietto() void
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
    -Set~Integer~ rinunciati
    +Coda()
    +nuovoNumero() int
    +getCorrente() int
    +avanza() int
    +rinuncia(int numero) boolean
    +personeDavanti(int mioNumero) int
}

Server o-- "1" ServerSocket
Server o-- "0..*" ClientHandler : clients
Server o-- "1" Coda : coda

ClientHandler --|> Thread : is a
ClientHandler *-- "1" Socket : client
ClientHandler *-- "1" MessageManager : messageManager
ClientHandler *-- "1" Sessione : sessione

MessageManager --> "1" ClientHandler : handler
MessageManager o-- "1" Coda : coda
MessageManager ..> Sessione : uses

```


