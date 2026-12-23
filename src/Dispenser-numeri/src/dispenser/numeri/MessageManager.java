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
    private String comando;
    private Sessione sessione;
    private String[] parti;
    
    public MessageManager(Coda coda, ClientHandler handler){
        this.coda = coda;
        this.handler = handler;
    }
    
    public void manage(String messaggio){
        if(messaggio == null || messaggio.trim().isEmpty()){
            handler.setAnswer("Comando non inserito");
            return;
        }
        
        split(messaggio);
        
        switch (comando) {
            case "NOME":
                if (parti.length < 2 || parti[1].trim().isEmpty()) {
                    handler.setAnswer("Uso corretto: NOME <tuo nome>");
                } 
                
                else {
                    sessione.setNome(parti[1].trim());
                    handler.setAnswer("Ciao " + sessione.getNome() + "! Nome salvato nella sessione.");
                }
                break;

            case "N":
                if (sessione.hasBiglietto()) {
                    String prefisso;
                    if(sessione.hasNome()){
                        prefisso = sessione.getNome() + ", hai";
                    }
                    
                    else{
                        prefisso = "Hai";
                    }
                    
                    handler.setAnswer(prefisso + " già un biglietto attivo: " + sessione.getNBiglietto());
                } 
                
                else {
                    int n = coda.nuovoNumero();
                    sessione.setNBiglietto(n);
                    String nome = sessione.hasNome() ? " (" + sessione.getNome() + ")" : "";
                    handler.setAnswer("Il tuo numero è: " + n + nome);
                }
                break;

            case "S":
                if (!sessione.hasBiglietto()) {
                    handler.setAnswer("Non hai nessun biglietto attivo. Usa N per prenderne uno.");
                } 
                
                else {
                    int mio = sessione.getNBiglietto();
                    int nCorrente = coda.getNCorrente();
                    String prefisso;
                    if (sessione.hasNome()) {
                        prefisso = sessione.getNome() + " | ";
                    } 
                    
                    else {
                        prefisso = "";
                    }

                    if (mio == nCorrente) {
                        handler.setAnswer(prefisso + "È il tuo turno! Biglietto: " + mio);
                    } 
                    
                    else if (mio < nCorrente) {
                        handler.setAnswer(prefisso + "Il tuo biglietto " + mio + " è già stato chiamato.");
                    } 
                    
                    else {
                        int davanti = coda.personeDavanti(mio);
                        handler.setAnswer(prefisso + "Biglietto: " + mio + " | Numero attuale: " + nCorrente + " | Persone davanti: " + davanti);
                    }
                }
                break;

            case "R":
                if (!sessione.hasBiglietto()) {
                    handler.setAnswer("Non hai nessun biglietto a cui rinunciare.");
                } 
                
                else {
                    int daAnnullare = sessione.getNBiglietto();
                    boolean ok = coda.rinuncia(daAnnullare);
                    sessione.rBiglietto();
                    String prefisso;
                    if (sessione.hasNome()) {
                        prefisso = sessione.getNome() + ", h";
                    } 
                    
                    else {
                        prefisso = "H";
                    }

                    if (ok) {
                        handler.setAnswer(prefisso + "ai rinunciato al biglietto " + daAnnullare);
                    } 
                    
                    else {
                        handler.setAnswer("Il biglietto " + daAnnullare + " era già stato superato.");
                    }
                }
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
                handler.setAnswer("Comando errato. Usa: NOME <nome>, N, S, R, C, P");
                break;
        }
    }
    
    public void split(String messaggio){
        this.parti = messaggio.trim().split(" ", 2);
        this.comando = parti[0].toUpperCase();
        this.sessione = handler.getSessione();
    }
}
