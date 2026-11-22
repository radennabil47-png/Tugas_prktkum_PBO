/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum8;

import java.util.Scanner;

public class Class2 {
    // Method untuk menghitung keliling
    static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan panjang: ");
        double p = input.nextDouble();
        
        System.out.print("Masukkan lebar: ");
        double l = input.nextDouble();
        
        double keliling = hitungKeliling(p, l);
        System.out.println("Keliling Persegi Panjang = " + keliling);
    }
}

