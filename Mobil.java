package Pertemuan7;

public class Mobil {
     String merk;
     int tahun;

    public Mobil(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    public void info() {
        System.out.println("Merk: " + merk + ", Tahun: " + tahun);
    }

    public static void main(String[] args) {
        Mobil m = new Mobil("Toyota", 2018);
        m.info(); 
    }
}

