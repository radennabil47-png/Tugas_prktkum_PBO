package tugaspraktikum9;

class HewanPeliharaan {
    public String nama;

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends HewanPeliharaan {
    public String display() {
        return nama;
    }
}

public class kucing {
    public static void main(String[] args) {
        Kucing k = new Kucing();
        k.nama = "Mochi";

        System.out.println("Nama Hewan : " + k.display());
        k.makan();
    }
}
