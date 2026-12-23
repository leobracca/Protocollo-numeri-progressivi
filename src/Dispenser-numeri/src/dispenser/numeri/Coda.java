/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispenser.numeri;

/**
 *
 * @author lbrac
 */
public class Coda {
    private int nAssegnato = 0;
    private int nCorrente = 0;
    
    public synchronized int nuovoNumero(){
        nAssegnato++;
        return nAssegnato;
    }
    
    public synchronized int getNCorrente(){
        return nCorrente;
    }
    
    public synchronized int prossimoNumero(){
        if(nCorrente < nAssegnato){
            nCorrente++;
        }
        
        return nCorrente;
    }
}
