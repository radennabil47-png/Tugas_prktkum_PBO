package tugaspraktikum9;

class MacamHewan {
    public void tampilMacam() {
        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
    }
}

class ContohHewan extends MacamHewan {
    public void tampilContoh() {
        System.out.println("Contoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    }
}

public class hewan {
    public static void main(String[] args) {
        ContohHewan h = new ContohHewan();
        h.tampilMacam();
        h.tampilContoh();
    }
}