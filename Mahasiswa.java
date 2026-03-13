/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

import java.util.ArrayList;
/**
 *
 * @author Asus defan
 */
class Mahasiswa {
    
    private ArrayList<Matkul> daftarMK = new ArrayList<>();
    
    public void tambahMK(Matkul mk) {
        daftarMK.add(mk);
    }
    
    public double hitungIPS() {
        double totalMutu = 0;
        int totalSKS = 0;
        
        for(Matkul mk : daftarMK) {
            totalMutu += mk.hitungMutu();
            totalSKS += mk.getSKS();
        }
        
        System.out.println("\nSKS YANG DIAMBIL = " + totalSKS);
        System.out.println("Total Bobot nilai = " + totalMutu);
        
        return totalMutu / totalSKS;
    }
}

