package tugaspraktikum9;

class BangunDatar {
    protected double alas;
    protected double tinggi;

    public BangunDatar(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class HitungSegitiga extends BangunDatar {
    public HitungSegitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class segitiga {
    public static void main(String[] args) {
        HitungSegitiga s = new HitungSegitiga(10, 8);
        System.out.println("Luas Segitiga (alas = 10, tinggi = 8): " + s.hitungLuas());
    }
}
