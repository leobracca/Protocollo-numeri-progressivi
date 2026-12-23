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
public class ClientHandler extends Thread {
    private Sessione sessione;
    private Socket client;
    private MessageManager message;
    private PrintWriter out;
    
    public ClientHandler(Socket client, Coda coda){
        this.sessione = new Sessione();
        this.client = client;
        this.message = new MessageManager(coda, this);
    }
    
    @Override
    public void run(){
        try{
            String messaggio;
            BufferedReader input = new BufferedReader(new InputStreamReader(client.getInputStream()));
            this.out = new PrintWriter(client.getOutputStream(), true);
            
            while((messaggio = input.readLine()) != null){
                message.manage(messaggio);
            }
        }
        
        catch(IOException e){
            System.out.println("Connessione chiusa con " + getClientIP());
        } 
        
        finally{
            try{
                client.close();
            }
            catch(IOException e){
                System.out.println("Errore nel chiudere un client");
            }
        }
    }
    
    public InetAddress getClientIP(){
        return client.getInetAddress();
    }
    
    public void setAnswer(String answer){
        if(out != null){
            out.println(answer);
        }
    }
    
    public Sessione getSessione(){
        return sessione;
    }
}
