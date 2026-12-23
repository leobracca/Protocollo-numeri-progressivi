/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dispenser.numeri;

/**
 *
 * @author lbrac
 */
public class DispenserNumeri {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int porta = 7777;
        Server s = new Server(porta);
        s.avvia();
    }
    
}
