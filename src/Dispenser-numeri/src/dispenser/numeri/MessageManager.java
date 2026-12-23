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
    
    public void manage(String messaggio){
        if(messaggio == null || messaggio.trim().isEmpty()){
            handler.setAnswer("Comando non inserito");
            return;
        }
        
        String comando = messaggio.trim().toUpperCase();
        
        switch(comando){
            case "N":
                int n = coda.nuovoNumero();
                handler.setAnswer("Il tuo numero è: " + n);
                break;
                
            case "C":
                int nCorrente = coda.getNCorrente();
                handler.setAnswer("Numero attuale: " + nCorrente);
                break;

            case "P":
                int prossimo = coda.prossimoNumero();
                handler.setAnswer("Avanzato al numero: " + prossimo);
                break;
            default:
                handler.setAnswer("Comando errato");
                break;
        }
    }
}
