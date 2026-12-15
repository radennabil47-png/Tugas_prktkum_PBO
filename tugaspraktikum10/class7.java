package tugaspraktikum10;


class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model Kendaraan : " + model);
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Informasi Mobil ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println("Model : " + model);
        System.out.println();
    }
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Informasi Pesawat ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println("Model : " + model);
        System.out.println();
    }
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Informasi Kapal Laut ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println("Model : " + model);
        System.out.println();
    }
}

public class class7 {
    public class7() {
        Mobil mobil = new Mobil("2026", "Toyota Avanza", "MPV");
        Pesawat pesawat = new Pesawat("737-800", "Boeing", "Pesawat Komersial");
        KapalLaut kapal = new KapalLaut("Ferry", "KM Kelud", "Kapal Penumpang");

        mobil.informasi();
        pesawat.informasi();
        kapal.informasi();
    }

    public static void main(String[] args) {
        new class7();
    }
}

