/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum8;

class SumpahPemuda {
    // Konstruktor
    public SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    // Method untuk kalimat lanjutan
    void tampilkanSumpah() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}   
    
public class Class4 {
    public static void main(String[] args) {
        // Saat objek dibuat, konstruktor otomatis terpanggil
        SumpahPemuda sp = new SumpahPemuda();
        
        // Memanggil method lanjutan
        sp.tampilkanSumpah();
    }
}


