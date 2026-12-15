package tugaspraktikum10;

//class 5 (penambahan setter & getter pada Produk),
//sekaligus  class 6 (Produk diubah menjadi abstract class)

abstract class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Setter dan Getter (Soal 5)
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    // Abstract method yang wajib di-override oleh subclass (Soal 6)
    public abstract String getInfoProduk();
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik -> Judul: " + getJudul() + " | Penulis: " + getPenulis() + " | Halaman: " + jumlahHalaman + " hal";
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games -> Judul: " + getJudul() + " | Penulis: " + getPenulis() + " | Waktu Main: " + waktuMain + " jam";
    }
}

public class class5 {
    public static void main(String[] args) {
        Komik k = new Komik("Detektif Conan", "Gosho Aoyama", 185);
        Games g = new Games("Grand Theft Auto V", "Rockstar Games", 120);

        // Contoh penggunaan setter
        k.setJudul("Detektif Conan Vol. 1");

        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}
