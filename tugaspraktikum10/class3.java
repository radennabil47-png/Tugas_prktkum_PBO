package tugaspraktikum10;


class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + " | Penulis: " + penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik -> Judul: " + judul + " | Penulis: " + penulis + " | Halaman: " + jumlahHalaman + " hal";
    }
}

class Games extends Produk {
    int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games -> Judul: " + judul + " | Penulis: " + penulis + " | Waktu Main: " + waktuMain + " jam";
    }
}

public class class3 {
    public static void main(String[] args) {
        Komik k = new Komik("Naruto", "Masashi Kishimoto", 200);
        Games g = new Games("Valorant", "Riot Games", 50);

        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}

