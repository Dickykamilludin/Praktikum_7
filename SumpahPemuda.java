package Pertemuan7;

public class SumpahPemuda {
    public SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    public void tampilkanSumpah() {
        System.out.println("Kami mengaku bertumpah darah yang satu,");
        System.out.println("Tanah air Indonesia,");
        System.out.println("Kami menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda(); 
        sp.tampilkanSumpah();                 
    }
}
