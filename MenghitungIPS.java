/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

import java.util.Scanner;
/**
 *
 * @author Asus defan
 */
public class MenghitungIPS {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Mahasiswa mhs = new Mahasiswa();
        System.out.print("Berapa jumlah Matkul?: ");
        int jumlah = input.nextInt();
        input.nextLine();
        for(int i=1;
                i<=jumlah; i++) {
            System.out.println("\nMata Kuliah ke-" + i);
            System.out.print("Mata Kuliah: ");
            String nama = input.nextLine();
            
            System.out.print("SKS: ");
            int sks = input.nextInt();
            input.nextLine();
            System.out.print("Nilai (Huruf): ");
            String nilai = input.nextLine();
            
            Matkul mk = new Matkul(nama,sks,nilai);
            
            mhs.tambahMK(mk);
        }
        
        System.out.println("\nIPS Semester = " + mhs.hitungIPS());
    }
}