/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

/**
 *
 * @author Asus defan
 */
class Matkul {
    
    private String namaMatkul;
    private int sks;
    private String nilaiHuruf;
    
    public Matkul(String namaMatkul, int sks, String nilaiHuruf) {
        this.namaMatkul = namaMatkul;
        this.sks = sks;
        this.nilaiHuruf = nilaiHuruf;
    }
    
    public double getBobot() {
       if(this.nilaiHuruf.equals("A")) {
           return 4.0;
       }
       else if(this.nilaiHuruf.equals("A-")) {
           return 3.7;
       }
       else if(this.nilaiHuruf.equals("B+")) {
           return 3.3;
       }
       else if(this.nilaiHuruf.equals("B")) {
           return 3.0;
       }
       else if(this.nilaiHuruf.equals("B-")) {
           return 2.7;
       }
       else if(this.nilaiHuruf.equals("C+")) {
           return 2.3;
       }
       else if(this.nilaiHuruf.equals("C")) {
           return 2.0;
       }
       else if(this.nilaiHuruf.equals("D")) {
           return 1.0;
       }
       else {
           return 0.0;
        
        }
    }
    
    public double hitungMutu() {
        return getBobot() * sks;
    }
    
    public int getSKS() {
        return sks;
    }
}