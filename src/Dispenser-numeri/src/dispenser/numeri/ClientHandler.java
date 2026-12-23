/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispenser.numeri;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
/**
 *
 * @author lbrac
 */
public class ClientHandler {
    private Socket client;
    private MessageManager message;
    private PrintWriter out;
    
    public ClientHandler(Socket client, Coda coda){
        this.client = client;
        this.message = new MessageManager(coda, this);
    }
}
