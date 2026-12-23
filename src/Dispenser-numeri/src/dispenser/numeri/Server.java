/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispenser.numeri;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
/**
 *
 * @author lbrac
 */
public class Server {
    private int porta;
    private ArrayList<ClientHandler> clients;
    private Coda coda;
    
    public Server(int porta){
        this.porta = porta;
        this.clients = new ArrayList<>();
        this.coda = new Coda();
    }
    
    public void avvia(){
        System.out.println("Server avviato nella porta " + porta);
        
        try(ServerSocket serverSocket = new ServerSocket(porta)){
            while(true){
                Socket client = serverSocket.accept();
                System.out.println("Nuovo client connesso " + client.getInetAddress());
                
                ClientHandler handler = new ClientHandler(client, coda);
                clients.add(handler);
                handler.start();
            }
        }
        
        catch(IOException e){
            System.out.println("Errore " + e.getMessage());
        }
    }
}
