/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum8;

import java.util.Scanner;

public class Class3 {
    // Method berparameter untuk menerapkan trik perhitungan
    static int tebakLahir(int bulan, int tanggal) {
        int langkah1 = (bulan * 5) + 6;
        int langkah2 = (langkah1 * 4) + 9;
        int langkah3 = (langkah2 * 5) + tanggal;
        int hasilAkhir = langkah3 - 165;
        return hasilAkhir;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan angka bulan lahir (1-12): ");
        int bln = input.nextInt();
        
        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tgl = input.nextInt();
        
        int hasil = tebakLahir(bln, tgl);
        System.out.println("Hasil akhir tebakan (Bulan & Tanggal) = " + hasil);
    }
}

