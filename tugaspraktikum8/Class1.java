/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum8;

class Mobil {
    String Merek;
    String Warna;
    
    void infoMobil() {
        System.out.println("merek Mobil : " + Merek);
        System.out.println("warna Mobil : " + Warna);
    }
}

public class Class1 {
    public static void main(String[] args) {
        Mobil m1 = new Mobil();
        m1.Merek = "Porsche 911";
        m1.Warna = "black";
        
        m1.infoMobil();
    }
}
