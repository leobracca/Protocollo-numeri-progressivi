/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispenser.numeri;
import java.util.ArrayList;
/**
 *
 * @author lbrac
 */
public class Coda {
    private int nAssegnato = 0;
    private int nCorrente = 0;
    private ArrayList<Integer> rinunciati = new ArrayList<>();
    
    public synchronized int nuovoNumero(){
        nAssegnato++;
        return nAssegnato;
    }
    
    public synchronized int getNCorrente(){
        return nCorrente;
    }
    
    public synchronized int prossimoNumero(){
        while(nCorrente < nAssegnato){
            nCorrente++;
            
            if(!rinunciati.contains(nCorrente)){
                return nCorrente;
            }
        }
        
        return nCorrente;
    }
    
    public synchronized boolean rinuncia(int numero){
        if(numero <= nCorrente || numero > nAssegnato){
            return false;
        }
        
        if(rinunciati.contains(numero)){
            return false;
        }
        
        rinunciati.add(numero);
        return true;
    }
    
    public synchronized int personeDavanti(int mioNumero){
        int davanti = 0;
        if(mioNumero <= nCorrente){
            return davanti;
        }
        
        for(int i = nCorrente + 1; i < mioNumero; i++){
            if(!rinunciati.contains(i)){
                davanti++;
            }
        }
        
        return davanti;
    }
}
