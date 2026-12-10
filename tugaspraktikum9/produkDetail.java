package tugaspraktikum9;

class ProdukDetail {
    public String judul;
    public String penulis;

    public ProdukDetail(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class KomikDetail extends ProdukDetail {
    public int jumlahHalaman;

    public KomikDetail(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    public String getInfoProduk() {
        return "Komik : " + judul + " | Penulis: " + penulis + " - " + jumlahHalaman + " Halaman.";
    }
}

class GamesDetail extends ProdukDetail {
    public int waktuMain;

    public GamesDetail(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    public String getInfoProduk() {
        return "Games : " + judul + " | Penulis: " + penulis + " ~ " + waktuMain + " Jam.";
    }
}

public class produkDetail {
    public static void main(String[] args) {
        KomikDetail produk1 = new KomikDetail(100, "Naruto", "Masashi Kishimoto");
        GamesDetail produk2 = new GamesDetail(50, "Uncharted", "Neil Druckmann");

        System.out.println(produk1.getInfoProduk());
        System.out.println(produk2.getInfoProduk());
    }
}
