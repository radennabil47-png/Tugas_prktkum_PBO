package tugaspraktikum9;

class BangunKubus {
    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class kubus {
    public static void main(String[] args) {
        BangunKubus k = new BangunKubus();
        k.setSisi(5);
        System.out.println("Sisi Kubus   : " + k.getSisi());
        System.out.println("Volume Kubus : " + k.hitungVolume());
    }
}
