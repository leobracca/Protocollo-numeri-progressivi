/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispenser.numeri;

/**
 *
 * @author lbrac
 */
public class MessageManager {
    private Coda coda;
    private ClientHandler handler;
    
    public MessageManager(Coda coda, ClientHandler handler){
        this.coda = coda;
        this.handler = handler;
    }
}
