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
    
    
}
