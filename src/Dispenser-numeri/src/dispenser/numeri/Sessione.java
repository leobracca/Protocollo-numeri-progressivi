/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispenser.numeri;

/**
 *
 * @author lbrac
 */
public class Sessione {
    private String nome;
    private int nBiglietto;
    
    public Sessione(){
        this.nome = null;
        this.nBiglietto = -1;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public boolean hasNome(){
        if(nome != null && !nome.trim().isEmpty()){
            return true;
        }
        
        return false;
    }
    
    public int getNBiglietto(){
        return nBiglietto;
    }
    
    public void setNBiglietto(int nBiglietto){
        this.nBiglietto = nBiglietto;
    }
    
    public boolean hasBiglietto(){
        return nBiglietto != -1;
    }
    
    public void rBiglietto(){
        this.nBiglietto = -1;
    }
}
