package tugaspraktikum9;

class Produk {
    public String judul;
    public String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    public String getInfoProduk() {
        return "Komik : " + judul + " | Penulis: " + penulis;
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    public String getInfoProduk() {
        return "Games : " + judul + " | Penulis: " + penulis;
    }
}

public class produk {
    public static void main(String[] args) {
        Komik produk1 = new Komik("Naruto", "Masashi Kishimoto");
        Games produk2 = new Games("Uncharted", "Neil Druckmann");

        System.out.println(produk1.getInfoProduk());
        System.out.println(produk2.getInfoProduk());
    }
}